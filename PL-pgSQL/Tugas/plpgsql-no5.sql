-- no 5

select * from credit_applications where customer_id = 798;

select * from customers;

create or replace procedure update_credit_application_status (p_application_id bigint)
language plpgsql as $$
declare
	v_birth_date date;
	v_monthly_income numeric;
	v_age int;
	v_loan_amount numeric;
	v_tenor_months int;
	v_monthly_installment numeric;
	v_dbr_percentage numeric;
	v_credit_status text;
	v_decision_reason text;
begin
	select
		c.birth_date,
		c.monthly_income,
		extract(year from age(c.birth_date)) as age,
		ca.loan_amount,
		ca.tenor_months
	into
		v_birth_date,
		v_monthly_income,
		v_age,
		v_loan_amount,
		v_tenor_months
	from credit_applications ca
	join customers c on ca.customer_id = c.id
	where p_application_id = ca.id;

	v_monthly_installment := calculate_monthly_installment(v_loan_amount, v_tenor_months);
	v_dbr_percentage := calculate_dbr(v_monthly_installment, v_monthly_income);
	v_credit_status := determine_credit_status(v_dbr_percentage, v_age,v_monthly_income);
	
	if v_credit_status = 'APPROVED' then
	    v_decision_reason := 'Eligible based on score and income capacity';
	elseif v_credit_status = 'REJECTED' then
	    v_decision_reason := 'Rejected due to risk policy or affordability issue';
	elseif v_credit_status = 'MANUAL_REVIEW' then
	    v_decision_reason := 'Needs analyst review due to borderline profile';
	else
	    v_decision_reason := 'Unknown decision status';
	end if;

	update credit_applications
	set
		status = v_credit_status,
		approved_at = case when v_credit_status = 'APPROVED' then now() else null end,
		rejected_at = case when v_credit_status = 'REJECTED' then now() else null end,
		manual_review_at = case when v_credit_status = 'MANUAL_REVIEW' then now() else null end,
		decision_reason = v_decision_reason,
		updated_at = now()
	WHERE id = p_application_id;

end; $$;

--call update_credit_application_status(30001);

--select * from credit_applications where id = 30001;