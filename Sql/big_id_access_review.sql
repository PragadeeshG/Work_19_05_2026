create table if not exists big_id_access_review(
review_id bigint not null,
review_name varchar(255) null,
review_scope varchar(255) null,
reviewer_name varchar(255) null,
review_start_date varchar(255) null,
review_end_date varchar(255) null,
review_outcome varchar(255) null,
status varchar(255) null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint big_id_access_review_pk primary key(review_id));