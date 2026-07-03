-- no 7

--select * from risk_assessments;
--
--select * from audit_logs;
--
select * from credit_applications;

create or replace procedure finalize_credit_application (p_application_id bigint, p_processed_by_user_id bigint)
language plpgsql as $$
declare
	v_customer_age int;
	v_old_loan_amount numeric;
	v_loan_amount numeric;
	v_tenor_months int;
	v_monthly_installment numeric;
	v_monthly_salary numeric;
	v_dbr_percentage numeric;
	v_old_status text;
	v_credit_status text;
	v_decision_reason text;
	v_risk_level text;
	v_risk_notes text;
	v_credit_application_old record;
	v_credit_application_new record;
	v_risk_assessment_id int;
	v_stored_dbr_percentage numeric;
	v_audit_action text;
	v_vehicle_price numeric;
	v_dp_amount numeric;

	v_income_score int;
	v_age_score int;
	v_loan_amount_score int;
	v_dbr_score int;
	v_raw_risk_score int;
begin
	if p_application_id is null then
		raise exception 'Application ID cannot be null'
		using errcode = '22004';
	end if;

	if p_processed_by_user_id is null then
		raise exception 'Processed by user ID cannot be null'
		using errcode = '22004';
	end if;

	if not exists (
		select 1 from customers where id = p_processed_by_user_id
	) then
		raise exception 'Processed by user not found: %', p_processed_by_user_id
		using errcode = 'P0002';
	end if;
	
	select
		extract(year from age(c.birth_date)) as age,
		ca.loan_amount,
		ca.status,
		ca.tenor_months,
		c.monthly_income,
		ca.vehicle_price,
		ca.dp_amount
	into
		v_customer_age,
		v_old_loan_amount,
		v_old_status,
		v_tenor_months,
		v_monthly_salary,
		v_vehicle_price,
		v_dp_amount
	from customers c join credit_applications ca
	on c.id = ca.customer_id
	WHERE ca.id = p_application_id
    FOR UPDATE;
	
	-- DEBUG
--    RAISE NOTICE 'v_old_status: %', v_old_status;
--    RAISE NOTICE 'v_old_loan_amount: %', v_old_loan_amount;
--    RAISE NOTICE 'v_vehicle_price: %', v_vehicle_price;
--    RAISE NOTICE 'v_dp_amount: %', v_dp_amount;
--    RAISE NOTICE 'v_tenor_months: %', v_tenor_months;
--    RAISE NOTICE 'v_customer_birth_date: %', v_customer_birth_date;
--    RAISE NOTICE 'v_monthly_salary: %', v_monthly_salary;
	
	v_loan_amount := calculate_loan_payment(v_vehicle_price, v_dp_amount);
	v_monthly_installment := calculate_monthly_installment(v_old_loan_amount, v_tenor_months);
	v_dbr_percentage := calculate_dbr(v_monthly_installment, v_monthly_salary);
	v_credit_status := determine_credit_status(v_dbr_percentage, v_customer_age, v_monthly_salary);

	v_income_score := CASE
        WHEN v_monthly_salary < 3000000 THEN 0
        WHEN v_monthly_salary < 5000000 THEN 60
        ELSE 100
    END;
    v_age_score := CASE
        WHEN v_customer_age < 21 THEN 0
        WHEN v_customer_age < 25 THEN 60
        ELSE 100
    END;
    v_loan_amount_score := CASE
        WHEN v_loan_amount <= (v_monthly_salary * 12) THEN 100
        WHEN v_loan_amount <= (v_monthly_salary * 36) THEN 60
        ELSE 30
    END;
    v_dbr_score := CASE
        WHEN v_dbr_percentage <= 35 THEN 100
        WHEN v_dbr_percentage <= 50 THEN 60
        ELSE 0
    END;

    v_raw_risk_score := ROUND(
        (v_income_score + v_age_score + v_loan_amount_score + v_dbr_score) / 4.0
    )::INTEGER;

	v_risk_level := case
		when v_raw_risk_score >= 70 then 'LOW'
		when v_raw_risk_score >= 45 then 'MEDIUM'
		else 'HIGH' end;

	v_stored_dbr_percentage := LEAST(v_dbr_percentage, 999.99)::NUMERIC(5, 2);
	
	v_decision_reason := CASE
        WHEN v_customer_age < 21 THEN 'Rejected due to minimum age policy'
        WHEN v_monthly_salary < 3000000 THEN 'Rejected due to minimum salary policy'
        WHEN v_dbr_percentage <= 35 THEN 'Eligible based on age, salary, and DBR policy'
        WHEN v_dbr_percentage <= 50 THEN 'Needs analyst review due to DBR policy'
        ELSE 'Rejected due to DBR policy'
    END;
	
	v_risk_notes := FORMAT(
        'Finalized by procedure. Monthly installment: %s, actual DBR: %s%%, stored DBR: %s%%.',
        v_monthly_installment,
        v_dbr_percentage,
		v_stored_dbr_percentage
    );

	-- DEBUG 
--    RAISE NOTICE 'v_customer_age: %', v_customer_age;
--    RAISE NOTICE 'v_age_score: %', v_age_score;
--    RAISE NOTICE 'v_loan_amount_score: %', v_loan_amount_score;
--    RAISE NOTICE 'v_dbr_score: %', v_dbr_score;
--    RAISE NOTICE 'v_risk_score: %', v_risk_score;
--    RAISE NOTICE 'v_risk_level: %', v_risk_level;
--    RAISE NOTICE 'v_decision_reason: %', v_decision_reason;
--    RAISE NOTICE 'v_risk_notes: %', v_risk_notes;
	
	insert into risk_assessments(
		credit_application_id,
		assessed_by,
		risk_score,
		risk_level,
		decision,
		income_score,
		age_score,
		loan_amount_score,
		dbr_score,
		previous_payment_score,
		dbr_percentage,
		notes,
		assessed_at,
		created_at,
		updated_at
	)
	values (
		p_application_id,
		p_processed_by_user_id,
		v_raw_risk_score,
		v_risk_level,
		v_credit_status,
		v_income_score,
		v_age_score,
		v_loan_amount_score,
		v_dbr_score,
		null,
		v_dbr_percentage,
		v_risk_notes,
		current_timestamp,
		current_timestamp,
		current_timestamp
	)
	returning id into v_risk_assessment_id;

--  done
--delete from fifapp_credit.risk_assessments where credit_application_id = 1;
--
--call finalize_credit_application(1, 1);
--
--select * from risk_assessments where credit_application_id = 1;
------------------------------------------------------------------------------

--	select
--		loan_amount,
--		status
--	into 
--		v_credit_applications_old
--	from credit_applications ca
--	where id = 5; 

	update credit_applications
	set
		loan_amount = v_loan_amount,
		approved_amount = case when v_credit_status = 'APPROVED' then v_loan_amount else null end,
		status = v_credit_status,
		approved_at = case when v_credit_status = 'APPROVED' then now() else null end,
		rejected_at = case when v_credit_status = 'REJECTED' then now() else null end,
		manual_review_at = case when v_credit_status = 'MANUAL_REVIEW' then now() else null end,
		cancelled_at = null,
		decision_reason = v_decision_reason,
		updated_at = current_timestamp
	WHERE id = p_application_id;
	
--	select
--		loan_amount,
--		status
--	into 
--		v_credit_applications_new
--	from credit_applications ca
--	where id = 5; 	

	if v_credit_status = 'APPROVED' then
		call generate_installments(p_application_id);
	end if;
	
	v_audit_action := case
		when v_credit_status = 'APPROVED' then 'APPROVE'
		when v_credit_status = 'REJECTED' then 'REJECT'
		else 'UPDATE'
	end;
	
	insert into audit_logs (
		user_id,
		entity_name,
		entity_id,
		action,
		old_value,
		new_value,
		created_at
	)
	values (
		p_processed_by_user_id,
		'credit_applications',
		p_application_id,
		v_audit_action,
		
		json_build_object(
			'status', v_old_status,
			'loan_amount', v_old_loan_amount
		)::TEXT,
		
		json_build_object(
			'status', v_credit_status,
			'loan_amount', v_loan_amount,
			'monthly_installment', v_monthly_installment,
			'dbr_percentage', v_dbr_percentage,
			'risk_assessment_id', v_risk_assessment_id
		)::TEXT,
		current_timestamp
	);

end; $$;






---------------------------------------

INSERT INTO credit_applications(
    application_number, customer_id, vehicle_id, branch_id, created_by,
    application_date, vehicle_price, dp_amount, loan_amount, approved_amount,
    tenor_months, interest_rate, status, submitted_at, approved_at, rejected_at,
    manual_review_at, cancelled_at, decision_reason, created_at, updated_at
)
VALUES (
    'APP-2026-30004',
    103, -- Menghubungkan ke ID customer 10001 yang baru dibuat
    1,     -- vehicle_id sesuai master data
    1,     -- branch_id sesuai master data
    1,     -- created_by (user id) sesuai master data
    CURRENT_DATE,
    15000000,
    12000000,
    3000000,  
    0,
    12,       
    0.15,
    'SUBMITTED', -- Lolos chk_credit_applications_status
    CURRENT_TIMESTAMP,
    NULL,
    NULL,
    NULL,
    NULL,
    '',
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
);

select * from credit_applications ca where application_number = 'APP-2026-30004';
select * from customers where id = 1;

call finalize_credit_application(30001, 1);