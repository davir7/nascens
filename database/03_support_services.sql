--
-- PostgreSQL database dump
--

\restrict iHNnL7uHX4HiNXIKNAHAUVvyedXn5geaWDCTsg1pbLJnIaTmOzSVvFWDgkFea3N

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
-- Data for Name: support_services; Type: TABLE DATA; Schema: public; Owner: -
--

INSERT INTO public.support_services (id, institution_id, title, description, modality, coverage, active, target_audience, university_code, eligibility_notes) VALUES (1, 1, '[TESTE] Apoio financeiro', 'Servico ficticio utilizado para testes do Nascens.', 'REMOTO', 'NACIONAL', true, 'GENERAL', NULL, NULL);
INSERT INTO public.support_services (id, institution_id, title, description, modality, coverage, active, target_audience, university_code, eligibility_notes) VALUES (2, 4, 'Orientação sobre programas sociais - Disque 121', 'Informações sobre Cadastro Único, Bolsa Família e outras ações do MDS. Não concede automaticamente benefícios ou auxílio financeiro. Atendimento humano em horários publicados no site.', 'REMOTO', 'NACIONAL', true, 'GENERAL', NULL, NULL);
INSERT INTO public.support_services (id, institution_id, title, description, modality, coverage, active, target_audience, university_code, eligibility_notes) VALUES (3, 5, 'Atenção básica e orientação para pré-natal - UAPS Centro', 'Unidade de Atenção Primária do SUS em Crateús. Procure a unidade para verificar acolhimento, área adscrita e organização do acompanhamento pré-natal. Não é pronto-socorro.', 'PRESENCIAL', 'MUNICIPAL', true, 'GENERAL', NULL, NULL);
INSERT INTO public.support_services (id, institution_id, title, description, modality, coverage, active, target_audience, university_code, eligibility_notes) VALUES (4, 3, 'Apoio emocional gratuito - Ligue 188', 'Escuta voluntária e sigilosa por telefone 188 em todo o Brasil, 24 horas. Não substitui psicoterapia ou atendimento de urgência.', 'REMOTO', 'NACIONAL', true, 'GENERAL', NULL, NULL);
INSERT INTO public.support_services (id, institution_id, title, description, modality, coverage, active, target_audience, university_code, eligibility_notes) VALUES (5, 6, 'Orientação e encaminhamento sobre violência - Ligue 180', 'Canal gratuito, 24 horas, para informações sobre direitos, proteção e serviços da rede, além de registro de denúncias. Em perigo imediato, acione 190.', 'REMOTO', 'NACIONAL', true, 'GENERAL', NULL, NULL);
INSERT INTO public.support_services (id, institution_id, title, description, modality, coverage, active, target_audience, university_code, eligibility_notes) VALUES (6, 7, 'Informações sobre o SUS - Disque Saúde 136', 'Canal de informações e ouvidoria do SUS. Pode orientar sobre acesso à rede de saúde, mas não realiza pré-natal, diagnóstico ou atendimento de emergência.', 'REMOTO', 'NACIONAL', true, 'GENERAL', NULL, NULL);
INSERT INTO public.support_services (id, institution_id, title, description, modality, coverage, active, target_audience, university_code, eligibility_notes) VALUES (7, 2, 'Orientação jurídica inicial - Alô Defensoria 129', 'Atendimento telefônico gratuito para informação jurídica, documentos e encaminhamento às unidades da Defensoria no Ceará, conforme critérios de atendimento.', 'REMOTO', 'ESTADUAL', true, 'GENERAL', NULL, NULL);
INSERT INTO public.support_services (id, institution_id, title, description, modality, coverage, active, target_audience, university_code, eligibility_notes) VALUES (8, 8, 'Acolhimento socioassistencial e orientação sobre benefícios - CRAS I - Crateús', 'Atendimento presencial de proteção social básica: acolhimento familiar (PAIF), orientação sobre Cadastro Único e benefícios, e possíveis encaminhamentos conforme avaliação profissional e território de referência. Não garante concessão de auxílio, moradia, vaga ou atendimento imediato. Confirme funcionamento antes de ir.', 'PRESENCIAL', 'MUNICIPAL', true, 'GENERAL', NULL, NULL);
INSERT INTO public.support_services (id, institution_id, title, description, modality, coverage, active, target_audience, university_code, eligibility_notes) VALUES (9, 9, 'Acolhimento socioassistencial e orientação sobre benefícios - CRAS II - Crateús', 'Atendimento presencial de proteção social básica: acolhimento familiar (PAIF), orientação sobre Cadastro Único e benefícios, e possíveis encaminhamentos conforme avaliação profissional e território de referência. Não garante concessão de auxílio, moradia, vaga ou atendimento imediato. Confirme funcionamento antes de ir.', 'PRESENCIAL', 'MUNICIPAL', true, 'GENERAL', NULL, NULL);
INSERT INTO public.support_services (id, institution_id, title, description, modality, coverage, active, target_audience, university_code, eligibility_notes) VALUES (10, 10, 'Acolhimento socioassistencial e orientação sobre benefícios - CRAS III - Crateús', 'Atendimento presencial de proteção social básica: acolhimento familiar (PAIF), orientação sobre Cadastro Único e benefícios, e possíveis encaminhamentos conforme avaliação profissional e território de referência. Não garante concessão de auxílio, moradia, vaga ou atendimento imediato. Confirme funcionamento antes de ir.', 'PRESENCIAL', 'MUNICIPAL', true, 'GENERAL', NULL, NULL);
INSERT INTO public.support_services (id, institution_id, title, description, modality, coverage, active, target_audience, university_code, eligibility_notes) VALUES (11, 11, 'Orientação sobre Auxílio Emergencial - UFC Crateús', 'Orientação sobre solicitação do Auxílio Emergencial da UFC para estudantes em vulnerabilidade socioeconômica que comprometa a frequência às aulas. Gravidez, perda de renda e risco habitacional podem ser situações agravantes. A concessão depende de avaliação institucional; confirme os critérios e procedimentos vigentes.', 'HIBRIDO', 'MUNICIPAL', true, 'UNIVERSITY_STUDENT', 'UFC', 'Destinado a estudantes de graduação presencial da UFC que atendam aos critérios da PRAE. Não garante concessão do benefício.');
INSERT INTO public.support_services (id, institution_id, title, description, modality, coverage, active, target_audience, university_code, eligibility_notes) VALUES (12, 12, 'Orientação sobre Regime Escolar Especial - UFC Crateús', 'Orientação para estudantes da UFC que enfrentam dificuldades para acompanhar as atividades acadêmicas durante a gestação ou maternidade. A regulamentação prevê regime escolar especial para gestantes a partir da 32ª semana e mães lactantes, observados os critérios institucionais. A solicitação é realizada pelo SIPPAG, com acompanhamento da coordenação do curso. O atendimento não garante aprovação automática e não substitui orientação da Universidade.', 'HIBRIDO', 'MUNICIPAL', true, 'UNIVERSITY_STUDENT', 'UFC', 'Destinado a estudantes da UFC. O regime especial exige avaliação institucional e documentação pertinente. Gestantes podem solicitar conforme as regras aplicáveis a partir da 32ª semana; mães lactantes possuem previsão específica de até 180 dias. Informações e procedimentos devem ser confirmados na UFC.');


--
-- Name: support_services_id_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.support_services_id_seq', 12, true);


--
-- PostgreSQL database dump complete
--

\unrestrict iHNnL7uHX4HiNXIKNAHAUVvyedXn5geaWDCTsg1pbLJnIaTmOzSVvFWDgkFea3N

