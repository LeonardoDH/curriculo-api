# Currículo API

API REST de currículo e portfólio profissional desenvolvida com Java e Spring Boot.

Permite que recrutadores e desenvolvedores consultem as informações profissionais de Leonardo Dimas diretamente pelo navegador, por meio do Swagger UI, sem necessidade de frontend.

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
