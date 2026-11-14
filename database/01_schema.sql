--
-- PostgreSQL database dump
--

\restrict NVt6sTF1nwcTWb2U3pVtf4nUAGvMpw20z9bfPcj0LZmaLYUZzu4EfagrEio0CAr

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
-- Name: public; Type: SCHEMA; Schema: -; Owner: -
--

CREATE SCHEMA IF NOT EXISTS public;


--
-- Name: SCHEMA public; Type: COMMENT; Schema: -; Owner: -
--

COMMENT ON SCHEMA public IS 'standard public schema';


SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: institutions; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.institutions (
    id bigint NOT NULL,
    name character varying(150) NOT NULL,
    description text,
    city character varying(100) NOT NULL,
    state character(2) NOT NULL,
    phone character varying(30),
    website character varying(255),
    source_url character varying(500),
    last_verified_at timestamp with time zone,
    verified boolean DEFAULT false NOT NULL,
    active boolean DEFAULT true NOT NULL,
    address character varying(255)
);


--
-- Name: institutions_id_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.institutions_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: institutions_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: -
--

ALTER SEQUENCE public.institutions_id_seq OWNED BY public.institutions.id;


--
-- Name: service_needs; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.service_needs (
    service_id bigint NOT NULL,
    need_type character varying(30) NOT NULL,
    CONSTRAINT chk_need_type CHECK (((need_type)::text = ANY ((ARRAY['FINANCEIRA'::character varying, 'EMOCIONAL'::character varying, 'SAUDE'::character varying, 'MORADIA'::character varying, 'JURIDICA'::character varying, 'VIOLENCIA'::character varying, 'APOIO_FAMILIAR'::character varying, 'ACADEMICA'::character varying])::text[])))
);


--
-- Name: support_services; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.support_services (
    id bigint NOT NULL,
    institution_id bigint NOT NULL,
    title character varying(150) NOT NULL,
    description text NOT NULL,
    modality character varying(20) NOT NULL,
    coverage character varying(20) NOT NULL,
    active boolean DEFAULT true NOT NULL,
    target_audience character varying(30) DEFAULT 'GENERAL'::character varying NOT NULL,
    university_code character varying(20),
    eligibility_notes text,
    CONSTRAINT chk_coverage CHECK (((coverage)::text = ANY ((ARRAY['MUNICIPAL'::character varying, 'ESTADUAL'::character varying, 'NACIONAL'::character varying])::text[]))),
    CONSTRAINT chk_modality CHECK (((modality)::text = ANY ((ARRAY['PRESENCIAL'::character varying, 'REMOTO'::character varying, 'HIBRIDO'::character varying])::text[])))
);


--
-- Name: support_services_id_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.support_services_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: support_services_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: -
--

ALTER SEQUENCE public.support_services_id_seq OWNED BY public.support_services.id;


--
-- Name: institutions id; Type: DEFAULT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.institutions ALTER COLUMN id SET DEFAULT nextval('public.institutions_id_seq'::regclass);


--
-- Name: support_services id; Type: DEFAULT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.support_services ALTER COLUMN id SET DEFAULT nextval('public.support_services_id_seq'::regclass);


--
-- Name: institutions institutions_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.institutions
    ADD CONSTRAINT institutions_pkey PRIMARY KEY (id);


--
-- Name: service_needs service_needs_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.service_needs
    ADD CONSTRAINT service_needs_pkey PRIMARY KEY (service_id, need_type);


--
-- Name: support_services support_services_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.support_services
    ADD CONSTRAINT support_services_pkey PRIMARY KEY (id);


--
-- Name: idx_institution_location; Type: INDEX; Schema: public; Owner: -
--

CREATE INDEX idx_institution_location ON public.institutions USING btree (state, city);


--
-- Name: idx_service_need_type; Type: INDEX; Schema: public; Owner: -
--

CREATE INDEX idx_service_need_type ON public.service_needs USING btree (need_type);


--
-- Name: support_services fk_service_institution; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.support_services
    ADD CONSTRAINT fk_service_institution FOREIGN KEY (institution_id) REFERENCES public.institutions(id);


--
-- Name: service_needs service_needs_service_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.service_needs
    ADD CONSTRAINT service_needs_service_id_fkey FOREIGN KEY (service_id) REFERENCES public.support_services(id) ON DELETE CASCADE;


--
-- PostgreSQL database dump complete
--

\unrestrict NVt6sTF1nwcTWb2U3pVtf4nUAGvMpw20z9bfPcj0LZmaLYUZzu4EfagrEio0CAr

