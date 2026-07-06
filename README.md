# API de Banco Digital

Uma API REST em Java com Spring Boot para simular operações bancárias básicas, com foco em regras de negócio, controle de saldo, transferências e histórico de transações.

## 🚀 Funcionalidades
- Abertura de conta bancária
- Depósito em conta
- Saque com validação de saldo
- Transferência entre contas
- Histórico de transações
- Extrato/statement da conta
- Validação de regras de negócio

## 🛠️ Tecnologias
- Java 17
- Spring Boot 2.7
- Spring Data JPA
- PostgreSQL
- Redis
- Docker Compose
- JUnit 5
- H2 para testes

## 📁 Estrutura do projeto
- controller: endpoints da API
- service: regras de negócio
- model: entidades Account e Transaction
- repository: acesso ao banco
- dto: respostas da API
- test: testes unitários

## ▶️ Como rodar localmente
1. Clone o repositório
2. Suba os serviços com Docker:
   ```bash
   docker compose up -d
   ```
3. Execute a aplicação:
   ```bash
   java -jar target/api-0.0.1-SNAPSHOT.jar
   ```

## 🧪 Testes
Para executar os testes:
```bash
mvn test
```

## 📡 Endpoints principais
- POST /api/accounts
- GET /api/accounts
- GET /api/accounts/{accountNumber}
- GET /api/accounts/{accountNumber}/statement
- POST /api/accounts/{accountNumber}/deposit
- POST /api/accounts/{accountNumber}/withdraw
- POST /api/accounts/{accountNumber}/transfer

## 🧾 Exemplo de uso
Criar conta:
```bash
curl -X POST http://localhost:8080/api/accounts -H "Content-Type: application/json" -d '{"ownerName":"Ana"}'
```

Depositar:
```bash
curl -X POST http://localhost:8080/api/accounts/123456/deposit -H "Content-Type: application/json" -d '{"amount":100.00}'
```

## 📌 Objetivo do projeto
Este projeto foi criado para praticar conceitos de:
- APIs REST
- arquitetura em camadas
- validação de regras de negócio
- persistência com banco relacional
- testes automatizados
- containerização com Docker

## 🔗 GitHub
O projeto está pronto para ser publicado no GitHub como exemplo de portfolio backend.
