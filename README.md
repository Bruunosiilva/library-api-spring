# 📚 Library Management API

API desenvolvida para o gerenciamento de acervos literários, permitindo o cadastro, listagem e consulta de livros com integração de resumos.

## 🛠️ Tecnologias Utilizadas
* **Java 21** & **Spring Boot 4.0.1**
* **Spring Data JPA** & **Hibernate**
* **MySQL** (Banco de Dados)
* **Spring Security** (Autenticação básica)
* **Swagger/OpenAPI** (Documentação da API)
* **Lombok** (Produtividade no código)

## 🚀 Como rodar o projeto
1. Clone o repositório.
2. Certifique-se de ter o MySQL instalado e crie o schema `biblioteca_db`.
3. Configure as credenciais do seu banco no ficheiro `src/main/resources/application.properties`.
4. Execute a aplicação através da classe `LibraryManagementApiApplication.java`.
5. Explore os endpoints através do Swagger em: `http://localhost:8080/swagger-ui/index.html`.

## 📖 Endpoints Principais
* `POST /api/livros`: Cadastra um novo livro.
* `GET /api/livros`: Lista todos os livros cadastrados.
* * `DELETE /api/livros/{id}`: Remove permanentemente um livro do acervo utilizando o seu ID.
