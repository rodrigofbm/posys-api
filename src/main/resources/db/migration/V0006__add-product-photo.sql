create table tb_product_photo (
	product_id int8 not null,
	active boolean not null default '1',
	file_name varchar(150) not null,
	description varchar(150),
	content_type varchar(80) not null,
	content_size int8 not null,
	created_at timestamp not null default (now() at time zone 'utc'),
	updated_at timestamp,
	primary key (product_id)
);

alter table tb_product_photo add constraint fk_product_photo_product foreign key (product_id) references tb_product(id);