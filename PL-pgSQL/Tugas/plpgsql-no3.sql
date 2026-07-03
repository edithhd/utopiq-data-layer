-- no 3
create or replace function calculate_dbr (p_monthly_installment numeric, p_monthly_income numeric)
returns numeric(18,2) language plpgsql as $$
declare
	dbr_percentage numeric;
begin
	dbr_percentage = (p_monthly_installment / p_monthly_income) * 100;
	return round(dbr_percentage, 2);
end;
$$;

--select calculate_dbr(1000000, 5000000);