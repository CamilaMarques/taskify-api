# 🚀 Taskify API

API RESTful desenvolvida para gerenciamento de tarefas. O sistema conta com regras de negócio essenciais, validações, tratamento global de erros e documentação interativa.

---

## 🛠️ Tecnologias e Ferramentas Utilizadas

* **Java 21**
* **Spring Boot 4.x** (Spring Web, Spring Data JPA, Validation)
* **Banco de Dados H2** (Em memória para execução rápida)
* **Springdoc OpenAPI (Swagger UI)** (Documentação interativa da API)
* **Lombok** (Redução de código boilerplate)
* **JUnit 5** (Testes automatizados)
* **Maven** (Gerenciamento de dependências)

---

## 📋 Funcionalidades da API

* **CRUD Completo de Tarefas:** Listagem, criação, busca por ID, atualização e exclusão.
* **Validação de Dados:** Uso de Bean Validation (`@NotBlank`, `@Size`) nas requisições.
* **Validação de Duplicidade:** Impede o cadastro de tarefas com títulos repetidos (Retorna HTTP `409 Conflict`).
* **Tratamento Global de Exceções:** Respostas de erro padronizadas e amigáveis (`@RestControllerAdvice`).
* **Documentação Interativa:** Swagger UI integrado para testes visuais diretos no navegador.

---

## ⚙️ Como Executar o Projeto

### Pré-requisitos
* **JDK 21** instalado na sua máquina.
* **IntelliJ IDEA Ultimate** (ou sua IDE de preferência) com suporte a Maven.

### Passos para rodar:

1. Clone o repositório:
   ```bash
   git clone [https://github.com/CamilaMarques/taskify-api.git](https://github.com/CamilaMarques/taskify-api.git)
