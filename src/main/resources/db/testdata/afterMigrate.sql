delete from public.tb_person_group;
delete from public.tb_store_payment_form;
delete from public.tb_store_user;
delete from public.tb_order_item;
delete from public.tb_order;
delete from public.tb_product_photo;
delete from public.tb_product;
delete from public.tb_store;
delete from public.tb_city;
delete from public.tb_group_permission;
delete from public.tb_group;
delete from public.tb_payment_form;
delete from public.tb_permission;
delete from public.tb_state;
delete from public.tb_user;

ALTER SEQUENCE tb_city_id_seq RESTART WITH 1;
ALTER SEQUENCE tb_group_id_seq RESTART WITH 1;
ALTER SEQUENCE tb_order_id_seq RESTART WITH 3;
ALTER SEQUENCE tb_order_item_id_seq RESTART WITH 1;
ALTER SEQUENCE tb_payment_form_id_seq RESTART WITH 1;
ALTER SEQUENCE tb_permission_id_seq RESTART WITH 1;
ALTER SEQUENCE tb_product_id_seq  RESTART WITH 1;
ALTER SEQUENCE tb_store_id_seq RESTART WITH 1;
ALTER SEQUENCE tb_state_id_seq RESTART WITH 1;
ALTER SEQUENCE tb_user_id_seq RESTART WITH 1;

INSERT INTO public.tb_state (id, name) VALUES (1, 'Bahia') ON CONFLICT DO NOTHING;
INSERT INTO public.tb_state (id, name) VALUES (2, 'São Paulo') ON CONFLICT DO NOTHING;
INSERT INTO public.tb_state (id, name) VALUES (3, 'Minas Gerais') ON CONFLICT DO NOTHING;

INSERT INTO public.tb_city (id, name, state_id) VALUES (1, 'Caculé', 1) ON CONFLICT DO NOTHING;
INSERT INTO public.tb_city (id, name, state_id) VALUES (2, 'Belo Horizonte', 3) ON CONFLICT DO NOTHING;
INSERT INTO public.tb_city (id, name, state_id) VALUES (3, 'Uberlândia', 3) ON CONFLICT DO NOTHING;
INSERT INTO public.tb_city (id, name, state_id) VALUES (4, 'São Paulo', 2) ON CONFLICT DO NOTHING;
INSERT INTO public.tb_city (id, name, state_id) VALUES (5, 'Campinas', 2) ON CONFLICT DO NOTHING;

INSERT INTO public.tb_store (id, name, delivery_fee, address_city_id, address_complement, address_neighborhood, address_number, address_street, address_zip_code) VALUES (1, 'Thai Gourmet', 10, 1, 'Perto dali', 'Centro', '223', 'Rua das Laranjas', '32443321') ON CONFLICT DO NOTHING;
INSERT INTO public.tb_store (id, name, delivery_fee, address_city_id, address_complement, address_neighborhood, address_number, address_street, address_zip_code) VALUES (2, 'Tuk Tuk Indiana', 15, 1,'Próximo a uma jubuticabeira', 'Pinheiros', '15', 'Rua Neymar Jr', '66544567') ON CONFLICT DO NOTHING;
INSERT INTO public.tb_store (id, name, delivery_fee, address_city_id, address_complement, address_neighborhood, address_number, address_street, address_zip_code) VALUES (3, 'Nakamura Sushi', 3, 1,'Um shopping em frente', 'Centro', '54', 'Avenida Cristiano Ronaldo', '43543000') ON CONFLICT DO NOTHING;

INSERT INTO public.tb_product (id, active, description, name, price, store_id) VALUES (1, '1', 'pad thai', 'Pad Thai',  12, 1) ON CONFLICT DO NOTHING;
INSERT INTO public.tb_product (id, active, description, name, price, store_id) VALUES (2, '1', 'salada picante de papaia', 'Som Tum', 15, 1) ON CONFLICT DO NOTHING;
INSERT INTO public.tb_product (id, active, description, name, price, store_id) VALUES (3, '1', 'pastel indiano', 'Samosa', 18, 2) ON CONFLICT DO NOTHING;
INSERT INTO public.tb_product (id, active, description, name, price, store_id) VALUES (4, '1', 'prato japones', 'Temaki',  21, 3) ON CONFLICT DO NOTHING;

INSERT INTO public.tb_payment_form (id, description) VALUES (1, 'Cartão de crédito') ON CONFLICT DO NOTHING;
INSERT INTO public.tb_payment_form (id, description) VALUES (2, 'Cartão de débito') ON CONFLICT DO NOTHING;
INSERT INTO public.tb_payment_form (id, description) VALUES (3, 'Dinheiro') ON CONFLICT DO NOTHING;

INSERT INTO public.tb_group(id, active, name) VALUES (1, '1', 'ADMINISTRATOR')  ON CONFLICT DO NOTHING;
INSERT INTO public.tb_group(id, active, name) VALUES (2, '1', 'CUSTOMER')  ON CONFLICT DO NOTHING;
INSERT INTO public.tb_group(id, active, name) VALUES (3, '1', 'SYSTEM')  ON CONFLICT DO NOTHING;

INSERT INTO public.tb_permission (id, name, description) VALUES (1, 'CONSULTAR_LOJAS', 'Permite consultar lojas') ON CONFLICT DO NOTHING;
INSERT INTO public.tb_permission (id, name, description) VALUES (2, 'EDITAR_LOJAS', 'Permite editar loja') ON CONFLICT DO NOTHING;
INSERT INTO public.tb_permission (id, name, description) VALUES (3, 'JOBS', 'Permite executar jobs') ON CONFLICT DO NOTHING;

INSERT INTO public.tb_group_permission (group_id, permission_id) VALUES (1, 1) ON CONFLICT DO NOTHING;
INSERT INTO public.tb_group_permission (group_id, permission_id) VALUES (1, 2) ON CONFLICT DO NOTHING;

INSERT INTO public.tb_group_permission (group_id, permission_id) VALUES (2, 1) ON CONFLICT DO NOTHING;

INSERT INTO public.tb_group_permission (group_id, permission_id) VALUES (3, 3) ON CONFLICT DO NOTHING;

INSERT INTO public.tb_store_payment_form (store_id, payment_form_id) VALUES (3,1) ON CONFLICT DO NOTHING;
INSERT INTO public.tb_store_payment_form (store_id, payment_form_id) VALUES (1,1) ON CONFLICT DO NOTHING;
INSERT INTO public.tb_store_payment_form (store_id, payment_form_id) VALUES (1,2) ON CONFLICT DO NOTHING;
INSERT INTO public.tb_store_payment_form (store_id, payment_form_id) VALUES (1,3) ON CONFLICT DO NOTHING;

INSERT INTO public.tb_user(id, active, email, name, password, cell_phone_prefix, cell_phone_ddd, cell_phone_number, cpf) VALUES (1, '1', 'admin@mail.com', 'admin', '$2a$10$FgikMofmttA9lzsM2aPMfOqqtL8Ocd2QoAvoLtaBeOgFKt0eh6UR6', 55, '077', 900000000, '60529222060') ON CONFLICT DO NOTHING;
INSERT INTO public.tb_user(id, active, email, name, password, cell_phone_prefix, cell_phone_ddd, cell_phone_number, cpf) VALUES (2, '1', 'system@posys.com.br', 'system', '$2a$10$FgikMofmttA9lzsM2aPMfOqqtL8Ocd2QoAvoLtaBeOgFKt0eh6UR6', 55, '077', 900000002, '65565394066') ON CONFLICT DO NOTHING;

INSERT INTO public.tb_person_group(user_id, group_id) VALUES (1, 1);
INSERT INTO public.tb_person_group(user_id, group_id) VALUES (2, 3);

INSERT INTO public.tb_order(id, active, code, address_complement, address_neighborhood, address_number, address_street, address_zip_code, address_city_id, delivery_free, status, subtotal, total_value, payment_form_id, customer_id, store_id) VALUES (1, '1', '80c59639-a8ca-431d-9964-f54fa8e15b42', null, 'Centro', '12', 'Rua da', '46300000', 1, 5, 'CONFIRMED', 15, 20, 1, 1, 1) ON CONFLICT DO NOTHING;
INSERT INTO public.tb_order(id, active, code, address_complement, address_neighborhood, address_number, address_street, address_zip_code, address_city_id, delivery_free, status, subtotal, total_value, payment_form_id, customer_id, store_id, created_at) VALUES (2, '1', '80c59639-a8ca-431d-9964-f54fa8e15b41', null, 'Centro', '12', 'Rua da', '46300000', 1, 5, 'DELIVERED', 15, 20, 1, 2, 1, '2019-11-03 02:00:30') ON CONFLICT DO NOTHING;

INSERT INTO public.tb_order_item(id, observation, quantity, product_id, order_id) VALUES (1, 'bla bla bla', 3, 1, 1);
INSERT INTO public.tb_order_item(id, observation, quantity, product_id, order_id) VALUES (2, 'bla bla bla', 3, 1, 2);