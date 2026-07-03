-- no 6

--select * from credit_applications;
--
--select * from credit_applications ca join installments i
--		on ca.id = i.credit_application_id
--where ca.status = 'APPROVED' and not exists (
--		select * from installments i where i.credit_application_id = ca.id
--	);

--select * from installments;
--select
--		application_date,
--		loan_amount,
--		tenor_months,
--		ca.status
--	from credit_applications ca join installments i
--		on ca.id = i.credit_application_id
--	where 30001 = ca.id and ca.status = 'APPROVED' and not exists (
--		select * from installments i where i.credit_application_id = ca.id
--	);

--select * from credit_applications where status = 'APPROVED'

create or replace procedure generate_installments (p_application_id bigint)
language plpgsql as $$
declare
	v_application_date date;
	v_loan_amount numeric;
	v_tenor_months int;
	v_status text;
	v_monthly_installment numeric;
	v_due_date DATE;
	v_approved_at DATE;
begin
	select
		application_date,
		loan_amount,
		tenor_months,
		status,
		approved_at
	into
		v_application_date,
		v_loan_amount,
		v_tenor_months,
		v_status,
		v_approved_at
	from credit_applications ca
	where p_application_id = ca.id and ca.status = 'APPROVED' and not exists (
		select * from installments i where i.credit_application_id = ca.id
	);

	v_monthly_installment := calculate_monthly_installment(v_loan_amount, v_tenor_months);

	LOCK TABLE fifapp_credit.installments IN EXCLUSIVE MODE;
	
	if v_status <> 'APPROVED' then
		raise exception 'Status tidak Approved';
	end if;

-- JANGAN LUPA ADA ERROR NULL DISINI	

	RAISE NOTICE 'tenor = %', v_tenor_months;
	for i in 1..v_tenor_months loop
		insert into installments(
			credit_application_id,
			installment_number,
			due_date,
			amount,
			paid_amount,
			outstanding_amount,
			payment_date,
			days_overdue,
			status,
			created_at,
			updated_at)
		values (
			p_application_id,
			i,
			(v_approved_at + (i * INTERVAL '1 month'))::date,
			v_monthly_installment,
			0,
			v_monthly_installment,
			null,
			0,
			'UNPAID',
			now(),
			now()
		);
	end loop;
end;
$$

--call generate_installments (30001)

select * from installments i join credit_applications ca
		on ca.id = i.credit_application_id
where ca.id = 30001;

--delete from installments where credit_application_id = 30001