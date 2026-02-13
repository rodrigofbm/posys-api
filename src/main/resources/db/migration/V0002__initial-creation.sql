create table tb_city (
	id  bigserial not null,
	active boolean not null default '1',
	name varchar(100) not null,
	created_at timestamp not null default (now() at time zone 'utc'),
	updated_at timestamp,
	state_id int8 not null, primary key (id)
);

create table tb_group (
	id  bigserial not null,
	active boolean not null default '1',
	name varchar(60),
	created_at timestamp not null default (now() at time zone 'utc'),
	updated_at timestamp,
	primary key (id)
);

create table tb_group_permission (
	group_id int8 not null,
	permission_id int8 not null
);

create table tb_payment_form (
	id  bigserial not null,
	active boolean not null default '1',
	description varchar(80) not null,
	created_at timestamp not null default (now() at time zone 'utc'),
	updated_at timestamp,
	primary key (id)
);

create table tb_permission (
	id  bigserial not null,
	active boolean not null default '1',
	description varchar(80),
	name varchar(60) not null,
	created_at timestamp not null default (now() at time zone 'utc'),
	updated_at timestamp,
	primary key (id)
);

create table tb_product (
	id  bigserial not null,
	active boolean not null default '1',
	description varchar(150),
	created_at timestamp not null default (now() at time zone 'utc'),
	updated_at timestamp,
	name varchar(80),
	price numeric(19, 2),
	store_id int8 not null,
	primary key (id)
);

create table tb_store (
	id  bigserial not null,
	active boolean not null default '0',
	address_complement varchar(100),
	address_neighborhood varchar(40),
	address_number varchar(10),
	address_street varchar(80),
	address_zip_code varchar(20),
	created_at timestamp not null default (now() at time zone 'utc'),
	delivery_fee numeric(19, 2) not null,
	name varchar(80) not null,
	updated_at timestamp,
	address_city_id int8,
	primary key (id)
);

create table tb_store_payment_form (
	store_id int8 not null,
	payment_form_id int8 not null
);

create table tb_state (
	id  bigserial not null,
	active boolean not null default '1',
	name varchar(40) not null,
	created_at timestamp not null default (now() at time zone 'utc'),
	updated_at timestamp,
	primary key (id)
);

create table tb_user (
	id  bigserial not null,
	active boolean not null default '1',
	created_at timestamp not null default (now() at time zone 'utc'),
	updated_at timestamp,
	email varchar(255) UNIQUE,
	address_complement varchar(100),
	address_neighborhood varchar(40),
	address_number varchar(10),
	address_street varchar(80),
	address_zipcode varchar(20),
	cell_phone_prefix char(3),
	cell_phone_ddd char(3),
	cell_phone_number varchar(9),
	cpf char(11),
	address_city_id int8,
	name varchar(255),
	password varchar(255),
	primary key (id)
);

create table tb_person_group (
	user_id int8 not null,
	group_id int8 not null
);

alter table tb_city add constraint fk_city_state foreign key (state_id) references tb_state;
alter table tb_group_permission add constraint fk_group_permission_permission foreign key (permission_id) references tb_permission;
alter table tb_group_permission add constraint fk_group_permission_group foreign key (group_id) references tb_group;
alter table tb_product add constraint fk_product_store foreign key (store_id) references tb_store;
alter table tb_store add constraint fk_store_address_city foreign key (address_city_id) references tb_city;
alter table tb_store_payment_form add constraint fk_store_payment_form_form foreign key (payment_form_id) references tb_payment_form;
alter table tb_store_payment_form add constraint fk_store_payment_form_store foreign key (store_id) references tb_store;
alter table tb_person_group add constraint fk_person_group_group foreign key (group_id) references tb_group;
alter table tb_person_group add constraint fk_person_group_person foreign key (user_id) references tb_user;