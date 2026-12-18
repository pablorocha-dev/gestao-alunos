{
  "info": {
    "_postman_id": "a7f3c8e1-2b4d-4c9a-9e12-1029384756ab",
    "name": "API Gestão de Alunos e Matrículas (RESTful)",
    "description": "Collection de testes e documentação da API RESTful de Gestão de Alunos e Matrículas em Java (Spring Boot), com autenticação HTTP Basic, tratamento global de erros e consumo da API externa ViaCEP.",
    "schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
  },
  "variable": [
    {
      "key": "baseUrl",
      "value": "http://localhost:8080"
    }
  ],
  "item": [
    {
      "name": "01 - Autenticação e Autorização",
      "description": "Testes de acesso sem credenciais (401) e acesso negado por perfil (403).",
      "item": [
        {
          "name": "Listar Cursos sem Autenticação (401)",
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "GET",
            "header": [],
            "url": {
              "raw": "{{baseUrl}}/api/v1/cursos",
              "host": ["{{baseUrl}}"],
              "path": ["api", "v1", "cursos"]
            },
            "description": "Demonstra erro 401 Unauthorized ao acessar um endpoint protegido sem credenciais."
          }
        },
        {
          "name": "Listar Cursos como USER (200)",
          "request": {
            "auth": {
              "type": "basic",
              "basic": [
                { "key": "username", "value": "user", "type": "string" },
                { "key": "password", "value": "1234", "type": "string" }
              ]
            },
            "method": "GET",
            "header": [],
            "url": {
              "raw": "{{baseUrl}}/api/v1/cursos",
              "host": ["{{baseUrl}}"],
              "path": ["api", "v1", "cursos"]
            },
            "description": "Usuário com perfil USER tem permissão apenas para leitura (GET)."
          }
        },
        {
          "name": "Criar Curso como USER (403)",
          "request": {
            "auth": {
              "type": "basic",
              "basic": [
                { "key": "username", "value": "user", "type": "string" },
                { "key": "password", "value": "1234", "type": "string" }
              ]
            },
            "method": "POST",
            "header": [
              { "key": "Content-Type", "value": "application/json" }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"nome\": \"Engenharia de Software\",\n  \"codigo\": \"ES-2026\",\n  \"cargaHoraria\": 3600,\n  \"vagas\": 30\n}"
            },
            "url": {
              "raw": "{{baseUrl}}/api/v1/cursos",
              "host": ["{{baseUrl}}"],
              "path": ["api", "v1", "cursos"]
            },
            "description": "Demonstra erro 403 Forbidden: usuário autenticado (USER), porém sem permissão ADMIN para escrita."
          }
        }
      ]
    },
    {
      "name": "02 - Cursos",
      "description": "Exposição de endpoints REST para cadastro e consulta de cursos.",
      "item": [
        {
          "name": "Criar Curso como ADMIN (201)",
          "request": {
            "auth": {
              "type": "basic",
              "basic": [
                { "key": "username", "value": "admin", "type": "string" },
                { "key": "password", "value": "1234", "type": "string" }
              ]
            },
            "method": "POST",
            "header": [
              { "key": "Content-Type", "value": "application/json" }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"nome\": \"Engenharia de Software\",\n  \"codigo\": \"ES-2026\",\n  \"cargaHoraria\": 3600,\n  \"vagas\": 30\n}"
            },
            "url": {
              "raw": "{{baseUrl}}/api/v1/cursos",
              "host": ["{{baseUrl}}"],
              "path": ["api", "v1", "cursos"]
            },
            "description": "Cria um novo curso com perfil ADMIN."
          }
        },
        {
          "name": "Criar Curso com Código Duplicado (409)",
          "request": {
            "auth": {
              "type": "basic",
              "basic": [
                { "key": "username", "value": "admin", "type": "string" },
                { "key": "password", "value": "1234", "type": "string" }
              ]
            },
            "method": "POST",
            "header": [
              { "key": "Content-Type", "value": "application/json" }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"nome\": \"Ciência da Computação\",\n  \"codigo\": \"CC-2026\",\n  \"cargaHoraria\": 3200,\n  \"vagas\": 40\n}"
            },
            "url": {
              "raw": "{{baseUrl}}/api/v1/cursos",
              "host": ["{{baseUrl}}"],
              "path": ["api", "v1", "cursos"]
            },
            "description": "Demonstra 409 Conflict via RegraDeNegocioException ao tentar cadastrar código já existente."
          }
        },
        {
          "name": "Buscar Curso por ID Inexistente (404)",
          "request": {
            "auth": {
              "type": "basic",
              "basic": [
                { "key": "username", "value": "admin", "type": "string" },
                { "key": "password", "value": "1234", "type": "string" }
              ]
            },
            "method": "GET",
            "header": [],
            "url": {
              "raw": "{{baseUrl}}/api/v1/cursos/999",
              "host": ["{{baseUrl}}"],
              "path": ["api", "v1", "cursos", "999"]
            },
            "description": "Demonstra 404 Not Found via RecursoNaoEncontradoException."
          }
        }
      ]
    },
    {
      "name": "03 - Alunos (CRUD + Consumo ViaCEP)",
      "description": "Cadastro de alunos consumindo a API externa ViaCEP via RestClient.",
      "item": [
        {
          "name": "Criar Aluno com CEP Real - ViaCEP (201)",
          "request": {
            "auth": {
              "type": "basic",
              "basic": [
                { "key": "username", "value": "admin", "type": "string" },
                { "key": "password", "value": "1234", "type": "string" }
              ]
            },
            "method": "POST",
            "header": [
              { "key": "Content-Type", "value": "application/json" }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"nome\": \"João Pereira\",\n  \"email\": \"joao.pereira@ifpa.edu.br\",\n  \"cpf\": \"98765432100\",\n  \"cep\": \"01001000\"\n}"
            },
            "url": {
              "raw": "{{baseUrl}}/api/v1/alunos",
              "host": ["{{baseUrl}}"],
              "path": ["api", "v1", "alunos"]
            },
            "description": "Envia apenas o CEP; o backend consome o ViaCEP e preenche logradouro, bairro, cidade e UF automaticamente."
          }
        },
        {
          "name": "Criar Aluno com Dados Inválidos (400)",
          "request": {
            "auth": {
              "type": "basic",
              "basic": [
                { "key": "username", "value": "admin", "type": "string" },
                { "key": "password", "value": "1234", "type": "string" }
              ]
            },
            "method": "POST",
            "header": [
              { "key": "Content-Type", "value": "application/json" }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"nome\": \"\",\n  \"email\": \"email-invalido\",\n  \"cpf\": \"123\",\n  \"cep\": \"123\"\n}"
            },
            "url": {
              "raw": "{{baseUrl}}/api/v1/alunos",
              "host": ["{{baseUrl}}"],
              "path": ["api", "v1", "alunos"]
            },
            "description": "Demonstra 400 Bad Request com o mapa de campos inválidos retornado pelo GlobalExceptionHandler."
          }
        },
        {
          "name": "Criar Aluno com CEP Inexistente no ViaCEP (404)",
          "request": {
            "auth": {
              "type": "basic",
              "basic": [
                { "key": "username", "value": "admin", "type": "string" },
                { "key": "password", "value": "1234", "type": "string" }
              ]
            },
            "method": "POST",
            "header": [
              { "key": "Content-Type", "value": "application/json" }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"nome\": \"Carlos Souza\",\n  \"email\": \"carlos@ifpa.edu.br\",\n  \"cpf\": \"11122233344\",\n  \"cep\": \"99999999\"\n}"
            },
            "url": {
              "raw": "{{baseUrl}}/api/v1/alunos",
              "host": ["{{baseUrl}}"],
              "path": ["api", "v1", "alunos"]
            },
            "description": "Demonstra o tratamento quando o ViaCEP retorna {\"erro\": true}."
          }
        },
        {
          "name": "Listar Alunos (200)",
          "request": {
            "auth": {
              "type": "basic",
              "basic": [
                { "key": "username", "value": "admin", "type": "string" },
                { "key": "password", "value": "1234", "type": "string" }
              ]
            },
            "method": "GET",
            "header": [],
            "url": {
              "raw": "{{baseUrl}}/api/v1/alunos",
              "host": ["{{baseUrl}}"],
              "path": ["api", "v1", "alunos"]
            }
          }
        },
        {
          "name": "Atualizar Aluno (PUT - 200)",
          "request": {
            "auth": {
              "type": "basic",
              "basic": [
                { "key": "username", "value": "admin", "type": "string" },
                { "key": "password", "value": "1234", "type": "string" }
              ]
            },
            "method": "PUT",
            "header": [
              { "key": "Content-Type", "value": "application/json" }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"nome\": \"João Pereira da Silva\",\n  \"email\": \"joao.pereira@ifpa.edu.br\",\n  \"cpf\": \"98765432100\",\n  \"cep\": \"66010000\"\n}"
            },
            "url": {
              "raw": "{{baseUrl}}/api/v1/alunos/2",
              "host": ["{{baseUrl}}"],
              "path": ["api", "v1", "alunos", "2"]
            },
            "description": "Atualiza os dados do aluno ID 2 e reconsulta o novo CEP no ViaCEP."
          }
        },
        {
          "name": "Excluir Aluno sem Matrícula (DELETE - 204)",
          "request": {
            "auth": {
              "type": "basic",
              "basic": [
                { "key": "username", "value": "admin", "type": "string" },
                { "key": "password", "value": "1234", "type": "string" }
              ]
            },
            "method": "DELETE",
            "header": [],
            "url": {
              "raw": "{{baseUrl}}/api/v1/alunos/2",
              "host": ["{{baseUrl}}"],
              "path": ["api", "v1", "alunos", "2"]
            },
            "description": "Retorna 204 No Content quando o aluno não possui matrículas vinculadas (se possuir, retorna 409 Conflict)."
          }
        }
      ]
    },
    {
      "name": "04 - Matrículas (POST, 409 e PATCH)",
      "description": "Vinculação entre Aluno e Curso, bloqueio de duplicidade e atualização parcial de status via PATCH.",
      "item": [
        {
          "name": "Criar Matrícula (201)",
          "request": {
            "auth": {
              "type": "basic",
              "basic": [
                { "key": "username", "value": "admin", "type": "string" },
                { "key": "password", "value": "1234", "type": "string" }
              ]
            },
            "method": "POST",
            "header": [
              { "key": "Content-Type", "value": "application/json" }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"alunoId\": 1,\n  \"cursoId\": 1\n}"
            },
            "url": {
              "raw": "{{baseUrl}}/api/v1/matriculas",
              "host": ["{{baseUrl}}"],
              "path": ["api", "v1", "matriculas"]
            },
            "description": "Cria matrícula para o Aluno 1 (Maria Silva) no Curso 1 (Ciência da Computação). Como status é opcional, nasce ATIVA."
          }
        },
        {
          "name": "Criar Matrícula Duplicada Ativa (409)",
          "request": {
            "auth": {
              "type": "basic",
              "basic": [
                { "key": "username", "value": "admin", "type": "string" },
                { "key": "password", "value": "1234", "type": "string" }
              ]
            },
            "method": "POST",
            "header": [
              { "key": "Content-Type", "value": "application/json" }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"alunoId\": 1,\n  \"cursoId\": 1\n}"
            },
            "url": {
              "raw": "{{baseUrl}}/api/v1/matriculas",
              "host": ["{{baseUrl}}"],
              "path": ["api", "v1", "matriculas"]
            },
            "description": "Demonstra 409 Conflict: aluno já possui matrícula ativa neste curso."
          }
        },
        {
          "name": "Listar Matrículas (200)",
          "request": {
            "auth": {
              "type": "basic",
              "basic": [
                { "key": "username", "value": "admin", "type": "string" },
                { "key": "password", "value": "1234", "type": "string" }
              ]
            },
            "method": "GET",
            "header": [],
            "url": {
              "raw": "{{baseUrl}}/api/v1/matriculas",
              "host": ["{{baseUrl}}"],
              "path": ["api", "v1", "matriculas"]
            }
          }
        },
        {
          "name": "Alterar Status da Matrícula (PATCH - 200)",
          "request": {
            "auth": {
              "type": "basic",
              "basic": [
                { "key": "username", "value": "admin", "type": "string" },
                { "key": "password", "value": "1234", "type": "string" }
              ]
            },
            "method": "PATCH",
            "header": [],
            "url": {
              "raw": "{{baseUrl}}/api/v1/matriculas/1/status?status=TRANCADA",
              "host": ["{{baseUrl}}"],
              "path": ["api", "v1", "matriculas", "1", "status"],
              "query": [
                { "key": "status", "value": "TRANCADA" }
              ]
            },
            "description": "Atualização parcial do status da matrícula (valores válidos: ATIVA, TRANCADA, CANCELADA)."
          }
        }
      ]
    }
  ]
}