-- no 2
create or replace function calculate_monthly_installment (p_loan_amount numeric, p_tenor_months int)
returns numeric(18,2) language plpgsql as $$
declare
	monthly_installment numeric;
begin
	monthly_installment = p_loan_amount / p_tenor_months;
	return round(monthly_installment, 2);
end;
$$;

--select calculate_monthly_installment(1000000, 5);