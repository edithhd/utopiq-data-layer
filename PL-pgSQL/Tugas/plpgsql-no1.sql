-- no 1
create or replace function calculate_loan_payment (p_vehicle_price numeric, p_dp_amount numeric) 
returns numeric(18,2) language plpgsql as $$
declare
	loan_amount numeric;
begin
	loan_amount = p_vehicle_price - p_dp_amount;
	return round(loan_amount, 2);
end;
$$;

--select calculate_loan_payment(1000000.00, 200000.5555);


