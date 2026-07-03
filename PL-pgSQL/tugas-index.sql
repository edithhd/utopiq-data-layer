-- PERTANYAAN 1
explain analyze select * from customers where city = 'Bogor';
create index idx_customers_city on customers(city);
--drop index idx_customers_city;

-- PERTANYAAN 2
explain analyze select * from customers where income_range = 'HIGH';
create index idx_customers_income_range on customers(income_range);
--drop index idx_customers_income_range;

-- PERTANYAAN 3
--select * from dealers
explain analyze select * from dealers where city = 'Jakarta' and region = 'Jabodetabek';
create index idx_dealers_city_region on dealers(city, region);
--drop index idx_dealers_city_region;

-- PERTANYAAN 4
--select * from vehicles
explain analyze select * from vehicles where dealer_id = 10;
create index idx_vehicles_dealer_id on vehicles(dealer_id);
--drop index idx_vehicles_dealer_id;

-- PERTANYAAN 5
explain analyze select * from vehicles where brand = 'Toyota' and model = 'Car Model 10';
create index idx_vehicles_brand_model on vehicles(brand, model);
--drop index idx_vehicles_brand_model;

-- PERTANYAAN 6
explain analyze select * from vehicles where vehicle_type = 'Car' AND vehicle_category = 'MPV';
create index idx_vehicles_vehicle_type_vehicle_category on vehicles(vehicle_type, vehicle_category);
--drop index idx_vehicles_vehicle_type_vehicle_category;

-- PERTANYAAN 7
explain analyze select * from credit_applications WHERE customer_id = 1001;
create index idx_credit_applications_customer_id on credit_applications(customer_id);
--drop index idx_credit_applications_customer_id;

-- PERTANYAAN 8
explain analyze select * from credit_applications WHERE vehicle_id = 501;
create index idx_credit_applications_vehicle_id on credit_applications(vehicle_id);
--drop index idx_credit_applications_vehicle_id;

-- PERTANYAAN 9
explain analyze select * from credit_applications WHERE branch_id = 3;
create index idx_credit_applications_branch_id on credit_applications(branch_id);
--drop index idx_credit_applications_branch_id;

-- PERTANYAAN 10
explain analyze select * from credit_applications WHERE created_by = 15;
create index idx_credit_applications_created_by on credit_applications(created_by);
--drop index idx_credit_applications_created_by;

-- PERTANYAAN 11
explain analyze select * from credit_applications WHERE application_date = DATE '2026-06-01';
create index idx_credit_applications_application_date on credit_applications(application_date);
--drop index idx_credit_applications_application_date;

-- PERTANYAAN 12
explain analyze select * from credit_applications WHERE status = 'MANUAL_REVIEW';
create index idx_credit_applications_status on credit_applications(status);
--drop index idx_credit_applications_status;

-- PERTANYAAN 13
explain analyze select * from credit_applications WHERE branch_id = 3
  AND application_date BETWEEN DATE '2026-06-01' AND DATE '2026-06-30'
  AND status = 'APPROVED';
create index idx_credit_applications_branch_id_application_date_status on credit_applications(branch_id, application_date, status);
--drop index idx_credit_applications_status;

-- PERTANYAAN 14
explain analyze select * from risk_assessments WHERE assessed_by = 754;
create index idx_risk_assessments_assessed_by on risk_assessments(assessed_by);
--drop index idx_risk_assessments_assessed_by;

-- PERTANYAAN 15
explain analyze select * from risk_assessments WHERE decision = 'APPROVED';
create index idx_risk_assessments_condition on risk_assessments(decision);
--drop index idx_risk_assessments_condition;

-- PERTANYAAN 16
explain analyze select * from risk_assessments WHERE risk_level = 'HIGH';
create index idx_risk_assessments_risk_level on risk_assessments(risk_level);
--drop index idx_risk_assessments_risk_level;

-- PERTANYAAN 17
explain analyze select * from risk_assessments WHERE assessed_at >= TIMESTAMP '2026-06-01 00:00:00';
create index idx_risk_assessments_assessed_at on risk_assessments(assessed_at);
--drop index idx_risk_assessments_assessed_at;

-- PERTANYAAN 18
explain analyze select * from installments WHERE credit_application_id = 1001;
create index idx_installments_credit_application_id on installments(credit_application_id);
--drop index idx_installments_credit_application_id;

-- PERTANYAAN 19
explain analyze select * from installments WHERE due_date = DATE '2026-06-25';
create index idx_installments_due_date on installments(due_date);
--drop index idx_installments_due_date;

-- PERTANYAAN 20
explain analyze select * from installments WHERE status = 'UNPAID';
create index idx_installments_status on installments(status);
--drop index idx_installments_status;

-- PERTANYAAN 21
explain analyze select * from installments WHERE status = 'UNPAID' AND due_date <= DATE '2026-06-25';
create index idx_installments_status_due_date on installments(status, due_date);
--drop index idx_installments_status_due_date;

-- PERTANYAAN 22
explain analyze select * from payments WHERE installment_id = 1;
create index idx_payments_installment_id on payments(installment_id);
--drop index idx_payments_installment_id;

-- PERTANYAAN 23
explain analyze select * from payments WHERE paid_by = 12;
create index idx_payments_paid_by on payments(paid_by);
--drop index idx_payments_paid_by;

-- PERTANYAAN 24
explain analyze select * from payments WHERE payment_date = DATE '2026-06-25';
create index idx_payments_payment_date on payments(payment_date);
--drop index idx_payments_payment_date;

-- PERTANYAAN 25
explain analyze select * from payments WHERE payment_method = 'TRANSFER'
  AND payment_channel = 'BRANCH';
create index idx_payments_payment_method on payments(payment_method);
--drop index idx_payments_payment_method;

-- PERTANYAAN 26
explain analyze select * from audit_logs WHERE user_id = 5;
create index idx_audit_logs_user_id on audit_logs(user_id);
--drop index idx_audit_logs_user_id;

-- PERTANYAAN 27
explain analyze select * from audit_logs WHERE entity_name = 'credit_applications' AND entity_id = 1001;
create index idx_audit_logs_entity_name_entity_id on audit_logs(entity_name, entity_id);
--drop index idx_audit_logs_entity_name_entity_id;

-- PERTANYAAN 28
explain analyze select * from audit_logs WHERE action = 'UPDATE';
create index idx_audit_logs_action on audit_logs(action);
--drop index idx_audit_logs_action;

-- PERTANYAAN 29
explain analyze select * from audit_logs WHERE created_at >= TIMESTAMP '2026-06-01 00:00:00';
create index idx_audit_logs_created_at on audit_logs(created_at);
--drop index idx_audit_logs_created_at;