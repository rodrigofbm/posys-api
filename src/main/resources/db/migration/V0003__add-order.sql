create table tb_order (
    id  bigserial not null,
    active boolean not null default '1',
    code varchar(36) not null UNIQUE,
    address_complement varchar(100),
	address_neighborhood varchar(40),
	address_number varchar(10),
	address_street varchar(80),
	address_zip_code varchar(20),
    address_city_id int8 not null,
    delivery_free numeric(19, 2),
    status varchar(30),
    subtotal numeric(19, 2),
    total_value numeric(19, 2),
    payment_form_id int8 not null,
    created_at timestamp not null default (now() at time zone 'utc'),
    updated_at timestamp,
    confirmed_at timestamp,
    delivery_at timestamp,
    delivered_at timestamp,
    canceled_at timestamp,
    customer_id int8 not null,
    store_id int8 not null,
    primary key (id)
);

create table tb_order_item (
    id  bigserial not null,
    observation varchar(80),
    quantity int4 not null,
    total_price numeric(19, 2),
    unit_price numeric(19, 2),
    product_id int8 not null,
    order_id int8 not null,
    primary key (id)
);

alter table tb_order add constraint fk_order_address_city foreign key (address_city_id) references tb_city;
alter table tb_order add constraint fk_order_payment_form foreign key (payment_form_id) references tb_payment_form;
alter table tb_order add constraint fk_order_customer foreign key (customer_id) references tb_user;
alter table tb_order add constraint fk_order_store foreign key (store_id) references tb_store;
alter table tb_order_item add constraint fk_order_item_product foreign key (product_id) references tb_product;
alter table tb_order_item add constraint fk_order_item_order foreign key (order_id) references tb_order;
