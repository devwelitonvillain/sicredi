# Channel - Preferências de Canal

API REST para gerenciamento de preferências de canal de comunicação (EMAIL, SMS, WHATSAPP).

## Tecnologias

- Java 21
- Spring Boot 4.0.6
- PostgreSQL 17
- Flyway (migrations)
- Arquitetura Hexagonal

## Pré-requisitos

- Java 21 (JDK)
- Docker e Docker Compose

## Como executar

```bash
# Subir o banco de dados
docker compose up -d

# Rodar a aplicação
./mvnw spring-boot:run
```

A API estará disponível em `http://localhost:8080`.

Swagger UI: `http://localhost:8080/swagger-ui.html`

## Endpoints

| Método | Rota               | Descrição              |
|--------|--------------------|------------------------|
| POST   | /preferencias      | Cria preferência       |
| GET    | /preferencias/{id} | Busca por ID           |
| PUT    | /preferencias/{id} | Atualiza preferência   |
| DELETE | /preferencias/{id} | Remove preferência     |
| GET    | /preferencias      | Lista todas            |

## Testes

```bash
./mvnw test
```
