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

### Configuração da inteligência artificial

O Nascens utiliza a API do Google Gemini para interpretação semântica dos relatos.

Para reproduzir integralmente as funcionalidades de inteligência artificial, é necessário obter uma chave própria no Google AI Studio e configurá-la no ambiente do backend, conforme a configuração da aplicação.

Por motivos de segurança, nenhuma chave de API pessoal é disponibilizada no repositório público.

O projeto também possui testes automatizados e foi validado com cenários fictícios. A execução das funcionalidades dependentes do Gemini exige credenciais válidas.

## Frontend

O frontend está disponível em um repositório separado:

https://github.com/davir7/nascens-frontend

## Estado do projeto

O Nascens encontra-se em estágio de protótipo acadêmico. As demonstrações utilizam dados fictícios. A solução não substitui atendimento médico, psicológico, jurídico ou assistência profissional especializada.

A utilização com pessoas reais dependerá de validações adicionais, incluindo revisão por especialistas, avaliações de usabilidade e adequação às exigências de proteção de dados.

## Como executar o Nascens localmente

### Pré-requisitos

- Java 21
- PostgreSQL
- Node.js e npm
- Chave própria da API Gemini para utilizar as funcionalidades de inteligência artificial

### 1. Configurar o banco de dados

Crie um banco PostgreSQL local e execute, na ordem, os scripts disponíveis na pasta `database/`:

1. `01_schema.sql`
2. `02_institutions.sql`
3. `03_support_services.sql`
4. `04_service_needs.sql`

Configure os parâmetros de conexão conforme o arquivo `src/main/resources/application.properties`.

### 2. Configurar a inteligência artificial

O backend utiliza a variável de ambiente `GEMINI_API_KEY` para acessar a API Gemini.

Configure também `DB_PASSWORD` com a senha do PostgreSQL, além dos demais parâmetros de conexão necessários.

As credenciais devem ser fornecidas localmente, nunca inseridas no repositório público.

### 3. Iniciar o backend

No terminal do Windows, dentro da pasta do backend:

```powershell
.\mvnw.cmd spring-boot:run
```

### 4. Iniciar o frontend

Em outro terminal, dentro da pasta do frontend:

```bash
npm ci
npm run dev
```

O frontend utiliza `http://localhost:8080` como endereço padrão do backend. Caso a API esteja em outro endereço, configure `VITE_API_BASE_URL`.

### 5. Executar os testes

No backend:

```powershell
.\mvnw.cmd clean test
```

No frontend:

```bash
npm test
```

### Observações

O Nascens é um protótipo acadêmico destinado a demonstrações com dados fictícios. A execução completa das funcionalidades semânticas depende de uma chave válida da API Gemini.

Nenhuma credencial pessoal é disponibilizada publicamente por razões de segurança.

