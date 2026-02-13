create table tb_store_user (
    store_id int8 not null,
    user_id int8 not null
);

alter table tb_store_user add constraint fk_store_user_user foreign key (user_id) references tb_user;
alter table tb_store_user add constraint fk_store_user_store foreign key (store_id) references tb_store;