# Nascens

**Plataforma de acolhimento e orientação com inteligência artificial para estudantes gestantes.**

O Nascens é um protótipo web desenvolvido para oferecer orientação inicial a estudantes gestantes em situação de vulnerabilidade, facilitando a identificação de necessidades e o acesso a informações sobre serviços de apoio, com foco na permanência universitária.

## Tecnologias utilizadas

- **Backend:** Java e Spring Boot
- **Banco de dados:** PostgreSQL
- **Inteligência artificial:** Google Gemini
- **Frontend:** React, TypeScript e Tailwind CSS
- **Prototipação inicial da interface:** Lovable

## Funcionalidades

- Triagem inicial de necessidades a partir de relatos textuais.
- Identificação de possíveis situações de urgência.
- Análise semântica com apoio do Gemini.
- Recomendação de serviços e instituições conforme as necessidades identificadas e a localidade.
- Apresentação de alertas e orientações em situações de risco.
- Tratamento de falhas e indisponibilidade da análise.

## Estrutura do repositório

- `src/` — Código-fonte do backend.
- `database/` — Scripts relacionados ao banco de dados.
- `pom.xml` — Dependências e configuração do Maven.
- `mvnw` e `mvnw.cmd` — Maven Wrapper.

## Testes e validação

O backend registrou **47 testes automatizados aprovados**, incluindo verificações relacionadas à triagem, identificação de urgências e funcionamento dos componentes.

A validação do protótipo também incluiu simulações com relatos fictícios e testes de integração.

## Frontend

O frontend está disponível em um repositório separado:

https://github.com/davir7/nascens-frontend

## Estado do projeto

O Nascens encontra-se em estágio de protótipo acadêmico. As demonstrações utilizam dados fictícios. A solução não substitui atendimento médico, psicológico, jurídico ou assistência profissional especializada.

A utilização com pessoas reais dependerá de validações adicionais, incluindo revisão por especialistas, avaliações de usabilidade e adequação às exigências de proteção de dados.

## Autoria e uso de inteligência artificial

A concepção da solução e o desenvolvimento do backend foram conduzidos pelo autor, com apoio pontual do ChatGPT para programação, revisão e documentação.

O Lovable foi utilizado na prototipação inicial da interface, enquanto o Gemini integra o processamento semântico da aplicação.
