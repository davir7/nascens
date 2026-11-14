--
-- PostgreSQL database dump
--

\restrict Gw7LG5GK0P2NOCnR9p2Omp6xe1AlUl10JQIz54nh2vsanjf41OHORcuG1jyoNQZ

-- Dumped from database version 18.6
-- Dumped by pg_dump version 18.6

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

--
-- Data for Name: service_needs; Type: TABLE DATA; Schema: public; Owner: -
--

INSERT INTO public.service_needs (service_id, need_type) VALUES (1, 'FINANCEIRA');
INSERT INTO public.service_needs (service_id, need_type) VALUES (2, 'FINANCEIRA');
INSERT INTO public.service_needs (service_id, need_type) VALUES (3, 'SAUDE');
INSERT INTO public.service_needs (service_id, need_type) VALUES (4, 'EMOCIONAL');
INSERT INTO public.service_needs (service_id, need_type) VALUES (5, 'JURIDICA');
INSERT INTO public.service_needs (service_id, need_type) VALUES (5, 'VIOLENCIA');
INSERT INTO public.service_needs (service_id, need_type) VALUES (6, 'SAUDE');
INSERT INTO public.service_needs (service_id, need_type) VALUES (7, 'JURIDICA');
INSERT INTO public.service_needs (service_id, need_type) VALUES (8, 'FINANCEIRA');
INSERT INTO public.service_needs (service_id, need_type) VALUES (8, 'APOIO_FAMILIAR');
INSERT INTO public.service_needs (service_id, need_type) VALUES (8, 'MORADIA');
INSERT INTO public.service_needs (service_id, need_type) VALUES (9, 'FINANCEIRA');
INSERT INTO public.service_needs (service_id, need_type) VALUES (9, 'APOIO_FAMILIAR');
INSERT INTO public.service_needs (service_id, need_type) VALUES (9, 'MORADIA');
INSERT INTO public.service_needs (service_id, need_type) VALUES (10, 'FINANCEIRA');
INSERT INTO public.service_needs (service_id, need_type) VALUES (10, 'APOIO_FAMILIAR');
INSERT INTO public.service_needs (service_id, need_type) VALUES (10, 'MORADIA');
INSERT INTO public.service_needs (service_id, need_type) VALUES (11, 'FINANCEIRA');
INSERT INTO public.service_needs (service_id, need_type) VALUES (12, 'ACADEMICA');


--
-- PostgreSQL database dump complete
--

\unrestrict Gw7LG5GK0P2NOCnR9p2Omp6xe1AlUl10JQIz54nh2vsanjf41OHORcuG1jyoNQZ

