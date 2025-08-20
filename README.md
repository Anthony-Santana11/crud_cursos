# CRUD de Cursos - API REST

API REST desenvolvida em Java com Spring Boot para gerenciamento de cursos. Permite criar, listar, atualizar, deletar e consultar o status ativo dos cursos. Utiliza arquitetura baseada em casos de uso, DTOs para respostas enxutas e integração com banco de dados via JPA.

## Funcionalidades

- Criar curso
- Listar cursos
- Atualizar curso
- Deletar curso
- Consultar status ativo do curso

## Tecnologias

- Java 17+
- Spring Boot
- Maven
- JPA/Hibernate

## Como executar

1. Clone o repositório
2. Execute `mvn clean install`
3. Inicie a aplicação com `mvn spring-boot:run`
4. Acesse os endpoints via Postman ou outra ferramenta

## Exemplos de endpoints

- `GET /cursos/listar` — Lista todos os cursos
- `POST /cursos/criar` — Cria um novo curso
- `PUT /cursos/atualizar/{id}` — Atualiza um curso existente
- `DELETE /cursos/deletar/{id}` — Deleta um curso
- `PATCH /cursos/status/{id}` — Retorna apenas o status ativo do curso

## Autor

Anthony Santana
