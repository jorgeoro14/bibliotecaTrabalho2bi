# Biblioteca API

Trabalho da faculdade: uma API REST para gerenciar autores e livros de uma biblioteca, feita com Spring Boot. Tem CRUD completo, relacionamento entre autor e livro, login com Spring Security e documentação com Swagger.

## Tecnologias usadas

- Java 25
- Spring Boot 4.2.0 (Web, Data JPA, Security, DevTools)
- PostgreSQL 17
- Lombok
- springdoc-openapi (Swagger UI)
- Maven

## Como rodar o projeto

### 1. Banco de dados

Crie um banco PostgreSQL chamado `biblioteca` (na porta padrão 5432):

```sql
CREATE DATABASE biblioteca;
```

As tabelas são criadas automaticamente pelo Hibernate (`ddl-auto=update`), não precisa criar nada na mão.

### 2. Variáveis de ambiente

A senha do banco e as credenciais do usuário ADMIN inicial não ficam escritas no código, então antes de rodar é preciso definir essas variáveis de ambiente:

| Variável | Para que serve |
|---|---|
| `DB_PASSWORD` | senha do usuário `postgres` no PostgreSQL |
| `ADMIN_LOGIN` | login do usuário ADMIN criado automaticamente na primeira vez que a aplicação sobe |
| `ADMIN_PASSWORD` | senha desse usuário ADMIN |

No PowerShell, por exemplo:

```powershell
$env:DB_PASSWORD = "sua_senha_aqui"
$env:ADMIN_LOGIN = "admin"
$env:ADMIN_PASSWORD = "admin123"
```

Se `ADMIN_LOGIN`/`ADMIN_PASSWORD` não forem definidas, a aplicação sobe normalmente, só que sem nenhum usuário ADMIN cadastrado (nesse caso dá pra criar um usuário COMUM pelo `/usuarios` e depois promover ele direto no banco, se precisar).

### 3. Rodando a aplicação

```powershell
./mvnw.cmd spring-boot:run
```

A API sobe em `http://localhost:8080`.

### 4. Documentação (Swagger)

Com a aplicação rodando, acesse:

```
http://localhost:8080/swagger-ui.html
```

Lá dá pra testar todos os endpoints direto do navegador. Para os endpoints protegidos, clique em **Authorize** e informe o login/senha de um usuário cadastrado (via Basic Auth).

## Autenticação

A API usa **HTTP Basic**. Todo `GET` exige login (de qualquer usuário, ADMIN ou COMUM). Já `POST`, `PUT` e `DELETE` de autores e livros só funcionam para usuários com perfil **ADMIN**.

O cadastro público (`POST /usuarios`) sempre cria usuário com perfil **COMUM** — não tem como criar um ADMIN por essa rota, só o que já é criado automaticamente pela variável de ambiente.

## Endpoints

### Usuários

| Método | Rota | Acesso | Descrição |
|---|---|---|---|
| POST | `/usuarios` | público | cadastra um novo usuário (perfil COMUM) |

### Autores

| Método | Rota | Acesso | Descrição |
|---|---|---|---|
| POST | `/autores` | ADMIN | cria um autor |
| GET | `/autores` | autenticado | lista todos os autores |
| GET | `/autores/{id}` | autenticado | busca um autor pelo id |
| PUT | `/autores/{id}` | ADMIN | atualiza um autor |
| DELETE | `/autores/{id}` | ADMIN | exclui um autor (dá 409 se o autor tiver livro cadastrado) |
| GET | `/autores/{id}/livros` | autenticado | lista os livros de um autor específico |

### Livros

| Método | Rota | Acesso | Descrição |
|---|---|---|---|
| POST | `/livros` | ADMIN | cria um livro (precisa de um `autorId` existente) |
| GET | `/livros` | autenticado | lista livros, com filtros opcionais `titulo` e `anoPublicacao` na query string |
| GET | `/livros/{id}` | autenticado | busca um livro pelo id |
| PUT | `/livros/{id}` | ADMIN | atualiza um livro |
| DELETE | `/livros/{id}` | ADMIN | exclui um livro |

## Tratamento de erros

| Situação | Status |
|---|---|
| Recurso (autor/livro) não encontrado | 404 |
| Dados inválidos (campo obrigatório vazio, autor inexistente, etc.) | 400 |
| Excluir autor que tem livro cadastrado | 409 |
