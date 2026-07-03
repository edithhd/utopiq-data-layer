---------- PL/SQL
do $$
declare message varchar(20) := 'Hello, World!';
begin raise notice'%', message;
end $$;

do $$
declare
customer varchar(20) := 'Rina';
salary int := 9000000;
begin raise notice 'Customer: %, Salary: %', customer, salary;
end $$

create or replace function say_hello() 
returns text language plpgsql as $$
begin
	return 'Hello from PostgreSQL';
end;
$$;

select say_hello();

create or replace function calculate_max_installment (monthly_income numeric) 
returns numeric language plpgsql as $$
begin
	return monthly_income * 0.3;
end;
$$;

select calculate_max_installment(10000);
-----------------------------------------------------------------------------------

create or replace function calculate_down_payment (vehicle_price numeric, dp_percentage numeric) 
returns numeric language plpgsql as $$
begin
	return vehicle_price * dp_percentage / 100;
end;
$$;

select calculate_down_payment(1000000, 20);
-------------------------------------------------------------------------------------

do $$
declare score int := 80;
begin
if score >= 75 then raise notice 'Lulus'; 
raise notice 'Tidak Lulus'; 
end if; 
end $$;

-------------------------------------------------------------------------------------
create or replace function determine_credit_status(monthly_income numeric)
returns text language plpgsql as $$
declare
	approved_min int := 8000000;
	manual_review_min int := 3000000;
begin
	if monthly_income >= approved_min then return 'APPROVED';
    elseif monthly_income >= manual_review_min and monthly_income < approved_min then return 'MANUAL_REVIEW';
	else return 'REJECTED';
end if;
end; $$;

select determine_credit_status(8000000);

--------------------------------------------------------------------------------------
create or replace procedure show_customer_income(
	p_customer_id BIGINT
)
language plpgsql as $$
declare
	v_customer_name varchar;
	v_monthly_income numeric;
begin
	select full_name, monthly_income
	into v_customer_name, v_monthly_income
	from fifapp_credit.customers
	where id = p_customer_id;

	raise notice 'Customer: %, Income: %', v_customer_name, v_monthly_income;
end;
$$;

