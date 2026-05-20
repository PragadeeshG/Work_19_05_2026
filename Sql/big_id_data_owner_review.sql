create table if not exists big_id_data_owner_review(
owner_id bigint not null,
owner_name varchar(255) null,
owner_email varchar(255) null,
business_unit varchar(255) null,
region_name varchar(255) null,
managed_asset_type varchar(255) null,
last_active_date varchar(255) null,
status varchar(255) null,
constraint big_id_data_owner_review_pk primary key(owner_id));