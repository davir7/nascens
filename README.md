# Nascens

**Plataforma de acolhimento e orientação com inteligência artificial para estudantes gestantes.**

O Nascens é um protótipo web desenvolvido para oferecer orientação inicial a estudantes gestantes em situação de vulnerabilidade, facilitando a identificação de necessidades e o acesso a informações sobre serviços de amparo, com foco na permanência universitária, no acolhimento à maternidade e na proteção da vida da gestante e do bebê, desde a gestação.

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

- `src/` — Código-fonte do backend e configurações da aplicação.
- `database/` — Scripts de estruturação e povoamento do banco de dados.
- `pom.xml` — Dependências e configuração do Maven.
- `mvnw` e `mvnw.cmd` — Maven Wrapper para execução do projeto.

## Como executar o Nascens localmente

### Pré-requisitos

- Java 21
- PostgreSQL
- Node.js e npm
- Chave própria da API Gemini para as funcionalidades de inteligência artificial

### 1. Configurar o banco de dados

Crie um banco PostgreSQL local e execute, na ordem, os scripts disponíveis na pasta `database/`:

1. `01_schema.sql`
2. `02_institutions.sql`
3. `03_support_services.sql`
4. `04_service_needs.sql`

Configure os parâmetros de conexão conforme o arquivo `src/main/resources/application.properties`.

### 2. Configurar as variáveis de ambiente

O backend utiliza as seguintes variáveis de ambiente:

- `DB_PASSWORD` — Senha de acesso ao PostgreSQL.
- `GEMINI_API_KEY` — Chave de acesso à API Gemini.

Uma chave própria pode ser obtida no [Google AI Studio](https://aistudio.google.com/).

Configure também os demais parâmetros de conexão com o banco, caso necessário.

Por motivos de segurança, nenhuma credencial pessoal é disponibilizada no repositório público. As funcionalidades dependentes do Gemini exigem uma chave válida.

### 3. Iniciar o backend

No terminal do Windows, dentro da pasta do backend, execute:

```powershell
.\mvnw.cmd spring-boot:run
```

O backend utiliza, por padrão, o endereço `http://localhost:8080`.

### 4. Iniciar o frontend

O frontend está disponível em um repositório separado:

https://github.com/davir7/nascens-frontend

Após obter o código, abra outro terminal na pasta do frontend e execute:

```bash
npm ci
npm run dev
```

Por padrão, o frontend utiliza `http://localhost:8080` para acessar o backend. Se necessário, configure a variável `VITE_API_BASE_URL` com o endereço correspondente à API.

## Testes e validação

O backend registrou **47 testes automatizados aprovados**, incluindo verificações relacionadas à triagem, à identificação de urgências e ao funcionamento dos componentes.

A validação técnica também incluiu testes de integração e simulações com relatos fictícios.

Para executar os testes do backend, utilize:

```powershell
.\mvnw.cmd clean test
```

Para executar os testes do frontend, utilize:

```bash
npm test
```

## Estado atual e limitações

O Nascens encontra-se em estágio de **protótipo acadêmico**, destinado a demonstrações com dados fictícios.

A solução não substitui atendimento médico, psicológico, jurídico ou assistência profissional especializada. Sua utilização com pessoas reais dependerá de validações adicionais, incluindo revisão por especialistas, avaliações de usabilidade e adequação às exigências de proteção de dados.

O código-fonte é disponibilizado para consulta, análise técnica e reprodução do protótipo, respeitadas as dependências e configurações necessárias.
