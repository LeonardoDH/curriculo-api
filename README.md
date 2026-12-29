# Currículo API

Este é o meu currículo em formato de API.

Em vez de abrir um PDF, você pode explorar minhas experiências, competências, projetos e idiomas pelo navegador. Com a aplicação rodando, é só abrir o Swagger UI e consultar o que quiser.

O projeto foi feito com Java e Spring Boot e também mostra um pouco de como eu organizo e documento uma aplicação backend.

---

## Tecnologias

- Java 21
- Spring Boot 4.1.3
- Spring Data JPA
- PostgreSQL 16
- Springdoc OpenAPI (Swagger UI)
- Maven
- Docker

---

## Como executar localmente

### Pré-requisitos

- [Java 21](https://adoptium.net/)
- [Docker](https://www.docker.com/)

### 1. Clone o repositório

```bash
git clone https://github.com/LeonardoDH/curriculo-api.git
cd curriculo-api
```

### 2. Suba o banco de dados com Docker

```bash
docker run --name curriculo-postgres \
  -e POSTGRES_DB=curriculo_db \
  -e POSTGRES_USER=curriculo_user \
  -e POSTGRES_PASSWORD=curriculo_pass \
  -p 5432:5432 \
  -d postgres:16
```

### 3. Execute a aplicação

```bash
./mvnw spring-boot:run
```

A aplicação subirá na porta `8080`. Os dados do currículo são inseridos automaticamente na primeira execução.

---

## Documentação interativa

Acesse o Swagger UI em:

```
http://localhost:8080/swagger-ui/index.html
```

---

## Evidências de execução

Requisições executadas pelo Swagger UI com a aplicação rodando localmente.

### Visão geral dos endpoints
![Swagger UI com todos os endpoints](docs/images/01-swagger-overview.png)

### GET `/profiles` — 200 OK
![GET /profiles retornando o perfil](docs/images/02-get-profiles.png)

### GET `/experiences/1` — 200 OK
![GET /experiences/1 retornando uma experiência](docs/images/03-get-experience-by-id.png)

### GET `/skills?category=API` — 200 OK
![GET /skills filtrando por categoria](docs/images/04-get-skills-by-category.png)

### GET `/experiences/999` — 404 Not Found
![GET /experiences/999 retornando 404](docs/images/05-get-experience-not-found.png)

---

## Endpoints disponíveis

### Perfil
| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/profiles` | Retorna o perfil profissional |
| GET | `/profiles/{id}` | Retorna o perfil por ID |

### Experiências profissionais
| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/experiences` | Lista todas as experiências |
| GET | `/experiences/{id}` | Retorna uma experiência por ID |

### Competências
| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/skills` | Lista todas as competências |
| GET | `/skills?category={categoria}` | Filtra competências por categoria |
| GET | `/skills/{id}` | Retorna uma competência por ID |

### Projetos
| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/projects` | Lista todos os projetos |
| GET | `/projects/{id}` | Retorna um projeto por ID |

### Idiomas
| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/languages` | Lista todos os idiomas |

---

## Variáveis de ambiente

Consulte o arquivo `.env.example` para ver as variáveis necessárias.

Os valores padrão do `application.properties` já apontam para o container Docker configurado acima — nenhuma configuração adicional é necessária para rodar localmente.

---

## Estrutura do projeto

```
src/main/java/com/leonardodh/curriculo/
├── controller/     # Endpoints da API
├── service/        # Regras de negócio
├── repository/     # Acesso ao banco de dados
├── entity/         # Mapeamento das tabelas
├── dto/            # Objetos de resposta da API
└── exception/      # Tratamento de erros
```

---

## Autor

**Leonardo Dimas**
QA Sênior | Desenvolvedor Backend Java

GitHub: [github.com/LeonardoDH](https://github.com/LeonardoDH)
