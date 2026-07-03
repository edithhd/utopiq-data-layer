-- no 4
create or replace function determine_credit_status (p_dbr_percentage numeric, p_customer_age int, p_monthly_salary numeric)
returns varchar language plpgsql as $$
declare
	min_age int := 21;
	min_monthly_salary numeric := 3000000;
	min_dbr numeric := 50;
	review_dbr numeric := 50;
	approved_dbr numeric := 35;
begin
	return
		case
		when p_customer_age < min_age then 'REJECTED'
		when p_monthly_salary < min_monthly_salary then 'REJECTED'
		when p_dbr_percentage <= approved_dbr then 'APPROVED'
    	when p_dbr_percentage > approved_dbr and p_dbr_percentage <= min_dbr then 'MANUAL_REVIEW'
		else 'REJECTED'
end;
end; $$;

--select determine_credit_status(20, 20 ,5000000);
