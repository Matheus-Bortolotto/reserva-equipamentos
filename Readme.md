# 📦 API REST - Reserva de Equipamentos

Projeto desenvolvido para implementação de um CRUD completo do item **Equipamento**, utilizando **Spring Boot**, conforme requisitos da disciplina.

---

## 🚀 Tecnologias utilizadas

- Java 21
- Spring Boot 3.5.0
- Spring Data JPA
- Spring Security
- Bean Validation (Jakarta Validation)
- H2 Database (em memória)
- Swagger (OpenAPI)
- Maven

---

## 📌 Objetivo do projeto

Implementar uma API REST completa para gerenciamento de equipamentos, contendo:

- CRUD completo (Create, Read, Update, Delete)
- Persistência em banco de dados em memória (H2)
- Validação de dados com Bean Validation
- Segurança com autenticação (Spring Security)
- Documentação automática via Swagger

---

## 🏗️ Estrutura do projeto

```
src/main/java/com/fiap/reserva_equipamentos
├── ReservaEquipamentosApplication.java
└── api
    ├── config
    ├── controller
    ├── domain
    ├── dto
    ├── repository
    ├── service
    └── validation
```

---

## 🔐 Autenticação

A API utiliza autenticação básica (**Basic Auth**).

### Usuários disponíveis:

| Usuário   | Senha    | Permissão        |
|-----------|----------|------------------|
| professor | 123456   | Leitura          |
| admin     | admin123 | Total (CRUD)     |

---

## 📚 Endpoints da API

### 🔹 Listar todos os equipamentos

```
GET /api/equipamentos/todos
```

### 🔹 Listar apenas ativos

```
GET /api/equipamentos/ativos
```

### 🔹 Buscar por ID

```
GET /api/equipamentos/{id}
```

### 🔹 Buscar por descrição

```
GET /api/equipamentos?q=termo
```

### 🔹 Criar equipamento

```
POST /api/equipamentos
```

**Body:**
```json
{
  "descricao": "Notebook Dell",
  "ativo": true
}
```

### 🔹 Atualizar equipamento

```
PUT /api/equipamentos/{id}
```

**Body:**
```json
{
  "descricao": "Notebook Atualizado",
  "ativo": true
}
```

### 🔹 Excluir equipamento

```
DELETE /api/equipamentos/{id}
```

---

## ⚠️ Validação

O campo `descricao` é obrigatório. Exemplo inválido:

```json
{
  "descricao": "",
  "ativo": true
}
```

Retorno esperado:

```
400 Bad Request
```

---

## 🧪 Testes

A API pode ser testada via Swagger.

🔗 **Swagger UI:**

```
http://localhost:8080/swagger-ui
```

---

## 🗄️ Banco de dados H2

Banco em memória utilizado para desenvolvimento.

🔗 **Acesso ao H2:**

```
http://localhost:8080/h2-console
```

**Configuração:**

```
JDBC URL: jdbc:h2:mem:reserva
User:     sa
Password: (vazio)
```

**Query de exemplo:**

```sql
SELECT * FROM EQUIPAMENTO;
```

---

## ▶️ Como executar o projeto

### 1. Clonar o repositório

```bash
git clone <url-do-repositorio>
```

### 2. Abrir no IntelliJ ou VS Code

### 3. Rodar a aplicação

Executar a classe principal:

```
ReservaEquipamentosApplication.java
```

Ou via Maven:

```bash
mvn spring-boot:run
```

---

## 🧠 Conceitos aplicados

- Arquitetura em camadas (Controller, Service, Repository)
- Injeção de dependência
- Spring Data JPA (`JpaRepository`)
- Validação com anotações (Bean Validation)
- Spring Security (Basic Auth)
- Banco em memória H2
- Documentação com Swagger

---

## 🏁 Conclusão

O projeto atende aos requisitos propostos, implementando um CRUD completo para o recurso **Equipamento**, com persistência em memória, segurança e documentação, seguindo boas práticas do ecossistema Spring.