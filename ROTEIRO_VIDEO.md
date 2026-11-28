# Roteiro do vídeo (até 8 min)

Checklist de telas pra mostrar + tempo sugerido. Pode ajustar o ritmo, o importante é mostrar código + Swagger (ou Postman) e os status HTTP pedidos pelo professor.

## 1. Introdução (0:00 – 0:30)
Fale seu nome, a disciplina e o tema do trabalho (API de Biblioteca: Autor e Livro). Diga rapidamente as tecnologias: Spring Boot, Spring Data JPA, PostgreSQL, Spring Security, Swagger.

## 2. Estrutura do código (0:30 – 1:30)
Abra o projeto no IDE e mostre os pacotes: `model`, `dto`, `repository`, `service`, `controller`, `exception`, `security`, `config`. Explique rapidamente:
- Entidades JPA não viram request/response — isso é papel dos **DTOs** (`record`).
- As regras de negócio (validação) ficam no **Service**, com `if` simples (sem Bean Validation).
- `Livro` tem um `@ManyToOne` pra `Autor` — o relacionamento 1:N.

## 3. Login e autorização (1:30 – 2:30)
Mostre rapidamente:
- `Usuario` e o enum `Perfil` (ADMIN/COMUM).
- `SecurityConfig`: HTTP Basic, CSRF desativado (API stateless), e as regras `hasRole("ADMIN")` pra POST/PUT/DELETE de autor e livro.
- `AdminInicialConfig`: como o usuário ADMIN inicial é criado a partir de variável de ambiente.
- `UsuarioController`: cadastro público sempre cria perfil COMUM.

## 4. Swagger (2:30 – 3:00)
Abra `http://localhost:8080/swagger-ui.html`, mostre as rotas agrupadas, clique em **Authorize** e faça login com o usuário ADMIN.

## 5. Demonstração dos endpoints (3:00 – 7:00)
Pode usar o Swagger ou o Postman (o enunciado aceita os dois). Siga essa sequência:

1. `POST /usuarios` — cadastra um usuário comum → **201**
2. `POST /autores` autenticado como ADMIN → **201**
3. `POST /autores` autenticado como o usuário COMUM → **403** (mostra a autorização por perfil)
4. `GET /autores` → **200**, lista os autores
5. `GET /autores/{id}` com um id que não existe → **404**
6. `PUT /autores/{id}` com nome vazio → **400**
7. `PUT /autores/{id}` com dados válidos → **200**
8. `POST /livros` vinculando a um `autorId` existente → **201**, mostre a resposta trazendo o autor dentro do livro
9. `GET /autores/{id}/livros` → **200**, lista só os livros daquele autor (consulta com filtro no path)
10. `GET /livros` sem parâmetros, depois com `?titulo=...`, depois com `?titulo=...&anoPublicacao=...` → mostra o filtro funcionando com nenhum, um e dois parâmetros
11. `DELETE /autores/{id}` de um autor que tem livro → **409**
12. `DELETE /livros/{id}` e, em seguida, `DELETE /autores/{id}` → **204**
13. Qualquer requisição GET sem informar login/senha → **401**

## 6. Encerramento (7:00 – 8:00)
Resuma o que foi entregue (CRUD completo, relacionamento, duas consultas extras, login com autorização por perfil, Swagger) e agradeça.

---

# Lista de prints para o professor

1. Estrutura de pastas/pacotes do projeto.
2. Código do `AutorService` mostrando a validação com `if`.
3. Código da entidade `Livro` mostrando o `@ManyToOne`.
4. Código do `SecurityConfig` mostrando as regras `hasRole("ADMIN")`.
5. Swagger UI aberto com o botão **Authorize** preenchido.
6. `POST /usuarios` → 201.
7. `POST /autores` como ADMIN → 201.
8. `POST /autores` como usuário COMUM → 403.
9. `GET /autores` → 200 com a lista.
10. `GET /autores/{id}` inexistente → 404.
11. `PUT /autores/{id}` com dado inválido → 400.
12. `POST /livros` → 201, com o autor aninhado na resposta.
13. `GET /autores/{id}/livros` → 200.
14. `GET /livros?titulo=...&anoPublicacao=...` → 200, mostrando os três cenários (nenhum, um, dois parâmetros).
15. `DELETE /autores/{id}` de autor com livro → 409.
16. `DELETE /livros/{id}` e depois `DELETE /autores/{id}` → 204.
17. Requisição sem autenticação → 401.
