--
-- PostgreSQL database dump
--

\restrict YgtPOYbYo6yMdmEFRAEChIgWsZ2OxOfN7NAsXrCXYoroedYMQC6cDtCk2bWGieN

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
-- Data for Name: institutions; Type: TABLE DATA; Schema: public; Owner: -
--

INSERT INTO public.institutions (id, name, description, city, state, phone, website, source_url, last_verified_at, verified, active, address) VALUES (1, '[TESTE] Instituto Exemplo', 'Instituição fictícia utilizada para testar o Nascens.', 'Crateús', 'CE', NULL, NULL, NULL, NULL, true, false, NULL);
INSERT INTO public.institutions (id, name, description, city, state, phone, website, source_url, last_verified_at, verified, active, address) VALUES (2, 'Defensoria Pública do Estado do Ceará', 'Instituição estadual de orientação jurídica gratuita a quem atende aos critérios de assistência. O Alô Defensoria 129 orienta e encaminha para os núcleos competentes.', 'Fortaleza', 'CE', '129', 'https://www.defensoria.ce.def.br/', 'https://www.defensoria.ce.def.br/informacoes-ao-cidadao/alo-defensoria/', '2026-11-11 11:27:30.48299-03', true, true, NULL);
INSERT INTO public.institutions (id, name, description, city, state, phone, website, source_url, last_verified_at, verified, active, address) VALUES (3, 'Centro de Valorização da Vida (CVV)', 'Organização sem fins lucrativos que oferece apoio emocional gratuito pelo 188. O município informado é referência administrativa, não limite de cobertura.', 'São José dos Campos', 'SP', '188', 'https://cvv.org.br/', 'https://cvv.org.br/ligue-188-3/', '2026-11-11 11:27:30.48299-03', true, true, NULL);
INSERT INTO public.institutions (id, name, description, city, state, phone, website, source_url, last_verified_at, verified, active, address) VALUES (4, 'Ministério do Desenvolvimento e Assistência Social', 'Órgão federal responsável por políticas e programas de assistência social. Canal 121 oferece informações, não pagamento direto de benefícios.', 'Brasília', 'DF', '121', 'https://www.gov.br/mds/pt-br', 'https://www.gov.br/mds/pt-br/canais_atendimento/disque-social-121', '2026-11-11 11:27:30.48299-03', true, true, NULL);
INSERT INTO public.institutions (id, name, description, city, state, phone, website, source_url, last_verified_at, verified, active, address) VALUES (5, 'UAPS Centro - Crateús', 'Unidade pública de atenção primária do SUS, CNES 2480948, na Rua Gomes Coutinho, 630, bairro São Vicente, Crateús/CE. Consultar a unidade sobre território e agenda de pré-natal.', 'Crateús', 'CE', NULL, 'https://cnes2.datasus.gov.br/', 'https://cnes2.datasus.gov.br/Mod_Conjunto.asp?VCo_Unidade=2304102480948', '2026-11-11 11:27:30.48299-03', true, true, NULL);
INSERT INTO public.institutions (id, name, description, city, state, phone, website, source_url, last_verified_at, verified, active, address) VALUES (6, 'Ministério das Mulheres', 'Órgão responsável pelo Ligue 180, canal nacional de orientação, registro e encaminhamento de denúncias sobre violência contra mulheres.', 'Brasília', 'DF', '180', 'https://www.gov.br/mulheres/pt-br', 'https://www.gov.br/mulheres/pt-br/ligue180', '2026-11-11 11:27:30.48299-03', true, true, NULL);
INSERT INTO public.institutions (id, name, description, city, state, phone, website, source_url, last_verified_at, verified, active, address) VALUES (7, 'Ministério da Saúde', 'Órgão federal responsável pelo canal Disque Saúde 136 de informação e ouvidoria do SUS. O canal não substitui consulta nem emergência.', 'Brasília', 'DF', '136', 'https://www.gov.br/saude/pt-br', 'https://www.gov.br/saude/pt-br/canais-de-atendimento', '2026-11-11 11:27:30.48299-03', true, true, NULL);
INSERT INTO public.institutions (id, name, description, city, state, phone, website, source_url, last_verified_at, verified, active, address) VALUES (8, 'CRAS I - Crateús', 'Centro de Referência de Assistência Social, Fátima II. Unidade registrada em relação institucional de 2024. Confirmar atendimento, território e horários antes de encaminhar.', 'Crateús', 'CE', NULL, NULL, 'https://mpce.mp.br/wp-content/uploads/2024/08/EQUIPAMENTOS-DE-ASSISTENCIA-SOCIAL-NO-CEARA-ATUALIZADA-20_08-1.pdf', '2026-11-11 11:41:21.380358-03', true, true, 'Rua Oscar Lopes, s/n - Fátima II, Crateús - CE');
INSERT INTO public.institutions (id, name, description, city, state, phone, website, source_url, last_verified_at, verified, active, address) VALUES (9, 'CRAS II - Crateús', 'Centro de Referência de Assistência Social, Venâncios. Unidade registrada em relação institucional de 2024. Confirmar atendimento, território e horários antes de encaminhar.', 'Crateús', 'CE', NULL, NULL, 'https://mpce.mp.br/wp-content/uploads/2024/08/EQUIPAMENTOS-DE-ASSISTENCIA-SOCIAL-NO-CEARA-ATUALIZADA-20_08-1.pdf', '2026-11-11 11:41:21.380358-03', true, true, 'Rua Santa Rita, 100 - Venâncios, Crateús - CE');
INSERT INTO public.institutions (id, name, description, city, state, phone, website, source_url, last_verified_at, verified, active, address) VALUES (10, 'CRAS III - Crateús', 'Centro de Referência de Assistência Social, Campo Velho. Unidade registrada em relação institucional de 2024. Telefone obtido de lista de 2024; ainda não confirmado para 2026.', 'Crateús', 'CE', '(88) 3692-3711', NULL, 'https://mpce.mp.br/wp-content/uploads/2024/08/EQUIPAMENTOS-DE-ASSISTENCIA-SOCIAL-NO-CEARA-ATUALIZADA-20_08-1.pdf', '2026-11-11 11:41:21.380358-03', true, true, 'Rua Gentil Cardoso, 165 - Campo Velho, Conjunto São José, Crateús - CE');
INSERT INTO public.institutions (id, name, description, city, state, phone, website, source_url, last_verified_at, verified, active, address) VALUES (11, 'UFC - Divisão de Apoio Educacional (Crateús)', 'Unidade de apoio estudantil do Campus da UFC em Crateús.', 'Crateús', 'CE', '(88) 3691-9707', 'https://prae.ufc.br', 'https://prae.ufc.br/pt/auxilios-e-bolsas-estudantis/auxilio-emergencial/', '2026-11-13 15:32:42.238291-03', true, true, 'Bloco Administrativo, pavimento térreo, sala da DAE - Campus UFC Crateús');
INSERT INTO public.institutions (id, name, description, city, state, phone, website, source_url, last_verified_at, verified, active, address) VALUES (12, 'UFC - Orientação Acadêmica (Crateús)', 'Encaminhamento à coordenação de curso e aos canais oficiais da UFC para orientação sobre permanência acadêmica, regime escolar especial e procedimentos relacionados à gestação e maternidade.', 'Crateús', 'CE', '(88) 3691-9715', 'https://prae.ufc.br/pt/12378-2/', 'https://prograd.ufc.br/pt/prograd-divulga-portaria-no-4-2026-compilada-o-documento-reune-as-regras-e-diretrizes-relativas-ao-regime-escolar-especial/', '2026-11-13 18:14:55.792618-03', true, true, 'Avenida Professora Machadinha Lima, s/n - Príncipe Imperial, Crateús - CE');


--
-- Name: institutions_id_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.institutions_id_seq', 12, true);


--
-- PostgreSQL database dump complete
--

\unrestrict YgtPOYbYo6yMdmEFRAEChIgWsZ2OxOfN7NAsXrCXYoroedYMQC6cDtCk2bWGieN

