# API RESTful — Gestão de Alunos e Matrículas

Aplicação acadêmica desenvolvida em **Java com Spring Boot** para demonstrar na prática a exposição e o consumo de serviços RESTful, incluindo autenticação/autorização, validação de dados e tratamento global de exceções.

## Tecnologias Utilizadas
* **Java 25** (ou **Java 21**, conforme configurado no `pom.xml`)
* **Spring Boot 4.2.0** (WebMVC, Data JPA, Validation, Security)
* **Banco de Dados H2** em memória (dispensa instalação local)
* **RestClient** (nativo do Spring) para consumo da API externa **ViaCEP**
* **Postman** para testes e documentação interativa da API

---

## Como Executar o Projeto

1. Clone o repositório ou extraia o arquivo `.zip`.
2. No terminal, dentro da pasta raiz do projeto, execute:
   ```bash
   ./mvnw spring-boot:run
   ```
   *(No Windows PowerShell/CMD, use `mvnw.cmd spring-boot:run` ou execute a classe `GestaoAlunosApplication` pela IDE.)*
3. A aplicação subirá em `http://localhost:8080` com o perfil `test` (H2 em memória) e já carregará **2 cursos** e **1 aluno** iniciais automaticamente.
4. *(Opcional)* Console do banco H2: `http://localhost:8080/h2-console`  
   * **JDBC URL:** `jdbc:h2:mem:gestaoalunosdb` | **User:** `sa` | **Password:** *(em branco)*

---

## Autenticação e Perfis (HTTP Basic)

A API opera em modo **Stateless** (`SessionCreationPolicy.STATELESS`) com dois usuários em memória:

| Usuário | Senha | Perfil | Permissões |
| :--- | :--- | :--- | :--- |
| `user` | `1234` | `USER` | Apenas leitura (`GET /api/v1/**`) |
| `admin` | `1234` | `ADMIN` | Acesso completo (`GET`, `POST`, `PUT`, `PATCH`, `DELETE`) |

* Requisições sem credenciais retornam **`401 Unauthorized`**.
* Requisições de escrita feitas com `user` retornam **`403 Forbidden`**.

---

## Endpoints Principais (`/api/v1`)

| Método   | Rota                                             | Descrição                                                              |
| :------- | :----------------------------------------------- | :--------------------------------------------------------------------- |
| `GET`    | `/api/v1/cursos`                                 | Lista todos os cursos                                                  |
| `GET`    | `/api/v1/cursos/{id}`                            | Busca curso por ID                                                     |
| `POST`   | `/api/v1/cursos`                                 | Cadastra novo curso (`ADMIN`)                                          |
| `GET`    | `/api/v1/alunos`                                 | Lista todos os alunos                                                  |
| `GET`    | `/api/v1/alunos/{id}`                            | Busca aluno por ID                                                     |
| `POST`   | `/api/v1/alunos`                                 | Cadastra aluno **consumindo ViaCEP** pelo CEP informado (`ADMIN`)      |
| `PUT`    | `/api/v1/alunos/{id}`                            | Atualiza dados do aluno e reconsulta o CEP (`ADMIN`)                   |
| `DELETE` | `/api/v1/alunos/{id}`                            | Remove aluno sem matrículas vinculadas (`ADMIN`)                       |
| `GET`    | `/api/v1/matriculas`                             | Lista todas as matrículas                                              |
| `POST`   | `/api/v1/matriculas`                             | Realiza matrícula validando duplicidade e vagas (`ADMIN`)              |
| `PATCH`  | `/api/v1/matriculas/{id}/status?status=TRANCADA` | Altera apenas o status da matrícula (`ATIVA`, `TRANCADA`, `CANCELADA`) |

---

## Testando no Postman

1. Abra o **Postman** e clique em **Import**.
2. Selecione o arquivo `docs/postman_collection_gestao_de_alunos.json`.
3. Execute as pastas na ordem (`01` a `04`) para validar autenticação (`401`/`403`), validações (`400`), recursos inexistentes (`404`), regras de negócio (`409`), consumo do ViaCEP e atualização parcial (`PATCH`).