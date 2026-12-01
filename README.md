# API de Gerenciamento de Chamados
#### Aluno: Paulo Vitor de Souza Dias.
#### Matricula:2400151

API REST desenvolvida em Java com Spring Boot para cadastrar, listar, consultar, atualizar e excluir chamados.

## Tecnologias

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- Jakarta Validation
- Lombok
- MySQL
- Maven

## Estrutura do projeto

- `controller/chamadosController.java`: disponibiliza os endpoints HTTP.
- `service/chamadoService.java`: implementa as regras de acesso aos dados.
- `repository/chamadoRepository.java`: realiza operações no banco com JPA.
- `domain/cadastrar/cadastrarChamado.java`: representa um chamado e sua entidade no banco.
- `domain/Prioridade.java`: enumeração das prioridades.
- `application.properties`: configurações da aplicação e do banco de dados.

## Modelo de dados

```json
{
  "id": 1,
  "prioridade": "ALTA",
  "titulo": "Erro no sistema",
  "nomeSolicitante": "Paulo",
  "descricao": "O sistema apresenta erro ao realizar o login"
}
```

### Campos

| Campo | Obrigatório | Limite | Descrição |
|---|---|---:|---|
| `id` | Gerado automaticamente | - | Identificador do chamado |
| `nomeSolicitante` | Sim | 120 caracteres | Nome da pessoa solicitante |
| `titulo` | Sim | 80 caracteres | Título do chamado |
| `descricao` | Não | 200 caracteres | Detalhes da ocorrência |
| `prioridade` | Não | - | `BAIXA`, `MEDIA` ou `ALTA`. Quando nula, será `BAIXA` |

## Pré-requisitos

- Java JDK
- Maven
- MySQL
- IDE ou terminal

## Configuração do banco de dados

Crie uma instância do MySQL ou utilize uma existente. O projeto está configurado no arquivo `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/chamados?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=12345
spring.jpa.hibernate.ddl-auto=update
```

Altere o usuário e a senha conforme a configuração local do MySQL.

O banco `chamados` será criado automaticamente caso não exista. A tabela correspondente é definida pela anotação `@Table(name = "chamados")`.

## Executando o projeto

Na raiz do projeto:

### Windows

```powershell
.\mvnw.cmd spring-boot:run
```

### Maven instalado

```powershell
mvn spring-boot:run
```

A aplicação iniciará em:

```text
http://localhost:8080
``>

## Endpoints

### Cadastrar um chamado

```http
POST /chamados
Content-Type: application/json
```

Exemplo:

```json
{
  "nomeSolicitante": "Paulo",
  "titulo": "Erro no sistema",
  "descricao": "O sistema apresenta erro ao realizar o login",
  "prioridade": "ALTA"
}
```

Exemplo no PowerShell:

```powershell
Invoke-RestMethod `
  -Uri "http://localhost:8080/chamados" `
  -Method Post `
  -ContentType "application/json" `
  -Body '{"nomeSolicitante":"Paulo","titulo":"Erro no sistema","descricao":"O sistema apresenta erro ao realizar o login","prioridade":"ALTA"}'
```

Retorno esperado:

```json
{
  "id": 1,
  "prioridade": "ALTA",
  "titulo": "Erro no sistema",
  "nomeSolicitante": "Paulo",
  "descricao": "O sistema apresenta erro ao realizar o login"
}
```

Código HTTP:

- `201 Created`: chamado criado.
- `400 Bad Request`: campos obrigatórios ou limites inválidos.

### Listar todos os chamados

```http
GET /chamados
```

Exemplo:

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/chamados" -Method Get
``>

### Buscar chamado por ID

```http
GET /chamados/{id}
```

Exemplo:

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/chamados/1" -Method Get
```

Códigos HTTP:

- `200 OK`: chamado encontrado.
- `404 Not Found`: não existe chamado com o ID informado.

### Atualizar um chamado

```http
PUT /chamados/{id}
Content-Type: application/json
```

Exemplo:

```powershell
Invoke-RestMethod `
  -Uri "http://localhost:8080/chamados/1" `
  -Method Put `
  -ContentType "application/json" `
  -Body '{"nomeSolicitante":"Paulo Silva","titulo":"Erro corrigido","descricao":"Correção aplicada","prioridade":"MEDIA"}'
```

Códigos HTTP:

- `200 OK`: chamado atualizado.
- `400 Bad Request`: dados inválidos.
- `404 Not Found`: chamado não encontrado.

### Excluir um chamado

```http
DELETE /chamados/{id}
```

Exemplo:

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/chamados/1" -Method Delete
```

Códigos HTTP:

- `204 No Content`: chamado excluído.
- `404 Not Found`: chamado não encontrado.

## Validações

Os seguintes campos são validados pela API:

- `nomeSolicitante`: não pode estar vazio e possui no máximo 120 caracteres.
- `titulo`: não pode estar vazio e possui no máximo 80 caracteres.
- `descricao`: não pode ultrapassar 200 caracteres.
- `prioridade`: deve corresponder a `BAIXA`, `MEDIA` ou `ALTA`.

Prioridades não informadas ou enviadas como `null` são convertidas para `BAIXA`.