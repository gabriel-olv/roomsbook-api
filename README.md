# RoomsBook API

API REST para gerenciamento de usuários, quartos e reservas. O projeto utiliza Java 25, Spring Boot 4.2, Maven, PostgreSQL e Flyway para versionamento do esquema do banco de dados.

## Pré-requisitos

- Java Development Kit (JDK) 25 para executar a aplicação localmente.
- Docker com Docker Compose para iniciar os serviços em containers ou disponibilizar o PostgreSQL local.

O Maven Wrapper (`./mvnw`) está incluído no repositório, portanto não é necessário instalar o Maven separadamente.

## Execução local

A configuração padrão da aplicação ativa o perfil `dev`. Esse perfil, definido em `src/main/resources/application-dev.properties`, espera um PostgreSQL acessível em `localhost:5433`, com o banco `roomsbook`, usuário `dev` e senha `dev0`.

Por exemplo, é possível iniciar um banco local com Docker:

```bash
docker run --name roomsbook-postgres-dev \
  -e POSTGRES_DB=roomsbook \
  -e POSTGRES_USER=dev \
  -e POSTGRES_PASSWORD=dev0 \
  -p 5433:5432 \
  -d postgres:18
```

Com o PostgreSQL disponível, inicie a API na raiz do projeto:

```bash
./mvnw spring-boot:run
```

A aplicação ficará disponível em `http://localhost:8080`.

## Execução com Docker Compose

O Compose inicia a aplicação e o PostgreSQL em containers. Antes da primeira execução, crie o arquivo `.env` com base no exemplo e substitua a senha de exemplo:

```bash
cp .env.example .env
```

Configure `APP_DB_NAME`, `APP_DB_USER` e `APP_DB_PASS` em `.env`. O nome do banco pode ser omitido para usar o padrão `roomsbook`; usuário e senha devem ser definidos.

Inicie os serviços na raiz do projeto:

```bash
docker compose up --build
```

A API ficará disponível em `http://localhost:8080` e o PostgreSQL será exposto na porta `5432`. O Compose executa a aplicação com o perfil `prod`, que habilita Flyway e valida o esquema do banco. Isso é diferente da execução local com o perfil `dev`, que usa o endereço e as credenciais de banco descritos acima.

## API

Todas as rotas exigem a versão no caminho e usam o prefixo `/api/v1`. As operações de criação retornam `201 Created` e informam o recurso criado no cabeçalho `Location`; consultas retornam `200 OK` e operações de atualização ou ação retornam `204 No Content`.

### Usuários

| Método | Caminho | Operação |
| --- | --- | --- |
| `POST` | `/api/v1/users` | Cadastra um usuário. |
| `GET` | `/api/v1/users` | Lista usuários paginados. |
| `GET` | `/api/v1/users/{id}` | Consulta um usuário. |
| `PUT` | `/api/v1/users/{id}` | Atualiza os dados do usuário. |
| `DELETE` | `/api/v1/users/{id}` | Exclui o usuário. |

Exemplo de cadastro:

```bash
curl -i -X POST http://localhost:8080/api/v1/users \
  -H 'Content-Type: application/json' \
  -d '{"name":"Ana Souza"}'
```

### Quartos

| Método | Caminho | Operação |
| --- | --- | --- |
| `POST` | `/api/v1/rooms` | Cadastra um quarto. |
| `GET` | `/api/v1/rooms` | Lista quartos paginados. |
| `GET` | `/api/v1/rooms/{id}` | Consulta um quarto. |
| `PUT` | `/api/v1/rooms/{id}` | Atualiza os dados do quarto. |
| `DELETE` | `/api/v1/rooms/{id}` | Desativa o quarto. |
| `PATCH` | `/api/v1/rooms/{id}/activate` | Ativa o quarto. |

Exemplo de cadastro:

```bash
curl -i -X POST http://localhost:8080/api/v1/rooms \
  -H 'Content-Type: application/json' \
  -d '{"name":"Sala Azul","number":101,"capacity":8}'
```

### Reservas

| Método | Caminho | Operação |
| --- | --- | --- |
| `POST` | `/api/v1/reservations` | Cria uma reserva. |
| `GET` | `/api/v1/reservations/{id}` | Consulta uma reserva. |
| `GET` | `/api/v1/reservations` | Lista reservas de um quarto em um intervalo. |
| `PATCH` | `/api/v1/reservations/{id}/complete` | Conclui a reserva. |
| `PATCH` | `/api/v1/reservations/{id}/cancel` | Cancela a reserva. |

Para criar uma reserva, envie os identificadores do quarto e do usuário e um intervalo com data e hora de entrada (`checkIn`) e duração em minutos (`minutes`):

```bash
curl -i -X POST http://localhost:8080/api/v1/reservations \
  -H 'Content-Type: application/json' \
  -d '{"roomId":1,"userId":1,"interval":{"checkIn":"2027-01-15T14:00:00","minutes":60}}'
```

A listagem de reservas exige `roomId`, `checkIn` e `minutes` como parâmetros de consulta. O horário deve estar no presente ou no futuro, e a duração deve ser de pelo menos 10 minutos. Exemplo:

```bash
curl 'http://localhost:8080/api/v1/reservations?roomId=1&checkIn=2027-01-15T14:00:00&minutes=60&page=0&size=10&order.field=id&order.direction=ASCENDING'
```

### Paginação

As listagens aceitam `page` (página, começando em `0`), `size` (tamanho da página), `order.field` (campo de ordenação obrigatório) e `order.direction` (`ASCENDING` ou `DESCENDING`, padrão `ASCENDING`). Os padrões de `page` e `size` são `0` e `10`. O resultado contém `page`, `size`, `totalElements`, `totalPages` e `content`.

### Erros

Erros tratados pela API usam o formato `ProblemDetail`. A resposta inclui o status HTTP, uma descrição (`detail`), a rota (`instance`) e o instante (`timestamp`). Erros de validação também incluem `errors`, uma lista com o campo e a mensagem de cada problema. Por exemplo:

```json
{
  "type": "about:blank",
  "title": "Bad Request",
  "status": 400,
  "detail": "Validation error",
  "instance": "/api/v1/users",
  "timestamp": "2026-12-08T13:52:00Z",
  "errors": [
    { "field": "name", "message": "Name is required" }
  ]
}
```

## Testes

Execute a suíte com o Maven Wrapper:

```bash
./mvnw test
```

Os testes que usam Testcontainers iniciam um PostgreSQL 18 em container; mantenha o Docker instalado e em execução para rodar a suíte completa.