# API Documentation - Associação Xtreme

## Informações Gerais

- **Versão:** 1.0.0
- **Base URL:** `http://localhost:8080`
- **Descrição:** Sistema de gerenciamento da Associação Xtreme - Corrida, Trilha e Ciclismo
- **Tecnologias:** Spring Boot 3.2.1, Java 17, SQL Server

---

## Índice

1. [Membros](#membros)
2. [Eventos](#eventos)
3. [Schemas](#schemas)

---

## Membros

Gerenciamento de membros da associação.

### GET /api/membros
Listar todos os membros.

**Resposta de Sucesso (200 OK):**
```json
[
  {
    "id": 1,
    "nome": "João Silva",
    "email": "joao.silva@example.com",
    "telefone": "(11) 98765-4321",
    "dataNascimento": "1990-05-15",
    "dataCadastro": "2026-02-01",
    "modalidadePreferida": "CORRIDA",
    "ativo": true
  }
]
```

---

### GET /api/membros/ativos
Listar apenas membros ativos.

**Resposta de Sucesso (200 OK):**
```json
[
  {
    "id": 1,
    "nome": "João Silva",
    "email": "joao.silva@example.com",
    "telefone": "(11) 98765-4321",
    "dataNascimento": "1990-05-15",
    "dataCadastro": "2026-02-01",
    "modalidadePreferida": "CORRIDA",
    "ativo": true
  }
]
```

---

### GET /api/membros/{id}
Buscar membro por ID.

**Parâmetros:**
- `id` (path, obrigatório): ID do membro (Long)

**Resposta de Sucesso (200 OK):**
```json
{
  "id": 1,
  "nome": "João Silva",
  "email": "joao.silva@example.com",
  "telefone": "(11) 98765-4321",
  "dataNascimento": "1990-05-15",
  "dataCadastro": "2026-02-01",
  "modalidadePreferida": "CORRIDA",
  "ativo": true
}
```

**Resposta de Erro (404 Not Found):**
```json
{
  "timestamp": "2026-02-17T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Membro não encontrado",
  "path": "/api/membros/999"
}
```

---

### POST /api/membros
Criar um novo membro.

**Corpo da Requisição:**
```json
{
  "nome": "Maria Santos",
  "email": "maria.santos@example.com",
  "telefone": "(11) 91234-5678",
  "dataNascimento": "1995-08-20",
  "modalidadePreferida": "TRILHA"
}
```

**Validações:**
- `nome`: Obrigatório, não pode ser vazio
- `email`: Obrigatório, deve ser um email válido, único
- `telefone`: Obrigatório
- `modalidadePreferida`: Obrigatório, valores aceitos: `CORRIDA`, `TRILHA`, `CICLISMO`

**Resposta de Sucesso (201 Created):**
```json
{
  "id": 2,
  "nome": "Maria Santos",
  "email": "maria.santos@example.com",
  "telefone": "(11) 91234-5678",
  "dataNascimento": "1995-08-20",
  "dataCadastro": "2026-02-17",
  "modalidadePreferida": "TRILHA",
  "ativo": true
}
```

**Resposta de Erro (400 Bad Request):**
```json
{
  "timestamp": "2026-02-17T10:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Email é obrigatório",
  "path": "/api/membros"
}
```

---

### PUT /api/membros/{id}
Atualizar um membro existente.

**Parâmetros:**
- `id` (path, obrigatório): ID do membro (Long)

**Corpo da Requisição:**
```json
{
  "nome": "Maria Santos Silva",
  "email": "maria.santos@example.com",
  "telefone": "(11) 91234-5678",
  "dataNascimento": "1995-08-20",
  "modalidadePreferida": "CICLISMO"
}
```

**Resposta de Sucesso (200 OK):**
```json
{
  "id": 2,
  "nome": "Maria Santos Silva",
  "email": "maria.santos@example.com",
  "telefone": "(11) 91234-5678",
  "dataNascimento": "1995-08-20",
  "dataCadastro": "2026-02-17",
  "modalidadePreferida": "CICLISMO",
  "ativo": true
}
```

**Resposta de Erro (404 Not Found):**
Retorna quando o membro não é encontrado.

---

### DELETE /api/membros/{id}
Deletar um membro.

**Parâmetros:**
- `id` (path, obrigatório): ID do membro (Long)

**Resposta de Sucesso (204 No Content):**
Sem corpo de resposta.

---

### PATCH /api/membros/{id}/desativar
Desativar um membro (soft delete).

**Parâmetros:**
- `id` (path, obrigatório): ID do membro (Long)

**Resposta de Sucesso (204 No Content):**
Sem corpo de resposta.

---

## Eventos

Gerenciamento de eventos da associação.

### GET /api/eventos
Listar todos os eventos.

**Resposta de Sucesso (200 OK):**
```json
[
  {
    "id": 1,
    "nome": "Corrida Xtreme 2026",
    "descricao": "Corrida de 10km pela cidade",
    "dataHora": "2026-03-15T08:00:00",
    "local": "Parque Ibirapuera, São Paulo",
    "tipoEvento": "CORRIDA",
    "vagasDisponiveis": 100,
    "ativo": true
  }
]
```

---

### GET /api/eventos/ativos
Listar apenas eventos ativos.

**Resposta de Sucesso (200 OK):**
```json
[
  {
    "id": 1,
    "nome": "Corrida Xtreme 2026",
    "descricao": "Corrida de 10km pela cidade",
    "dataHora": "2026-03-15T08:00:00",
    "local": "Parque Ibirapuera, São Paulo",
    "tipoEvento": "CORRIDA",
    "vagasDisponiveis": 100,
    "ativo": true
  }
]
```

---

### GET /api/eventos/proximos
Listar próximos eventos (futuros).

**Resposta de Sucesso (200 OK):**
```json
[
  {
    "id": 1,
    "nome": "Corrida Xtreme 2026",
    "descricao": "Corrida de 10km pela cidade",
    "dataHora": "2026-03-15T08:00:00",
    "local": "Parque Ibirapuera, São Paulo",
    "tipoEvento": "CORRIDA",
    "vagasDisponiveis": 100,
    "ativo": true
  }
]
```

---

### GET /api/eventos/{id}
Buscar evento por ID.

**Parâmetros:**
- `id` (path, obrigatório): ID do evento (Long)

**Resposta de Sucesso (200 OK):**
```json
{
  "id": 1,
  "nome": "Corrida Xtreme 2026",
  "descricao": "Corrida de 10km pela cidade",
  "dataHora": "2026-03-15T08:00:00",
  "local": "Parque Ibirapuera, São Paulo",
  "tipoEvento": "CORRIDA",
  "vagasDisponiveis": 100,
  "ativo": true
}
```

**Resposta de Erro (404 Not Found):**
```json
{
  "timestamp": "2026-02-17T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Evento não encontrado",
  "path": "/api/eventos/999"
}
```

---

### GET /api/eventos/tipo/{tipoEvento}
Buscar eventos por tipo.

**Parâmetros:**
- `tipoEvento` (path, obrigatório): Tipo do evento
  - Valores aceitos: `CORRIDA`, `TRILHA`, `CICLISMO`, `TREINO`, `COMPETICAO`

**Exemplo:** `/api/eventos/tipo/CORRIDA`

**Resposta de Sucesso (200 OK):**
```json
[
  {
    "id": 1,
    "nome": "Corrida Xtreme 2026",
    "descricao": "Corrida de 10km pela cidade",
    "dataHora": "2026-03-15T08:00:00",
    "local": "Parque Ibirapuera, São Paulo",
    "tipoEvento": "CORRIDA",
    "vagasDisponiveis": 100,
    "ativo": true
  }
]
```

---

### POST /api/eventos
Criar um novo evento.

**Corpo da Requisição:**
```json
{
  "nome": "Trilha Radical 2026",
  "descricao": "Trilha de montanha com 15km de extensão",
  "dataHora": "2026-04-20T07:00:00",
  "local": "Serra da Cantareira, São Paulo",
  "tipoEvento": "TRILHA",
  "vagasDisponiveis": 50
}
```

**Validações:**
- `nome`: Obrigatório, não pode ser vazio
- `dataHora`: Obrigatório, formato ISO 8601 (yyyy-MM-dd'T'HH:mm:ss)
- `local`: Obrigatório, não pode ser vazio
- `tipoEvento`: Obrigatório, valores aceitos: `CORRIDA`, `TRILHA`, `CICLISMO`, `TREINO`, `COMPETICAO`
- `descricao`: Opcional, máximo 1000 caracteres

**Resposta de Sucesso (201 Created):**
```json
{
  "id": 2,
  "nome": "Trilha Radical 2026",
  "descricao": "Trilha de montanha com 15km de extensão",
  "dataHora": "2026-04-20T07:00:00",
  "local": "Serra da Cantareira, São Paulo",
  "tipoEvento": "TRILHA",
  "vagasDisponiveis": 50,
  "ativo": true
}
```

**Resposta de Erro (400 Bad Request):**
```json
{
  "timestamp": "2026-02-17T10:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Nome do evento é obrigatório",
  "path": "/api/eventos"
}
```

---

### PUT /api/eventos/{id}
Atualizar um evento existente.

**Parâmetros:**
- `id` (path, obrigatório): ID do evento (Long)

**Corpo da Requisição:**
```json
{
  "nome": "Trilha Radical 2026 - Edição Especial",
  "descricao": "Trilha de montanha com 20km de extensão",
  "dataHora": "2026-04-20T07:00:00",
  "local": "Serra da Cantareira, São Paulo",
  "tipoEvento": "TRILHA",
  "vagasDisponiveis": 60
}
```

**Resposta de Sucesso (200 OK):**
```json
{
  "id": 2,
  "nome": "Trilha Radical 2026 - Edição Especial",
  "descricao": "Trilha de montanha com 20km de extensão",
  "dataHora": "2026-04-20T07:00:00",
  "local": "Serra da Cantareira, São Paulo",
  "tipoEvento": "TRILHA",
  "vagasDisponiveis": 60,
  "ativo": true
}
```

**Resposta de Erro (404 Not Found):**
Retorna quando o evento não é encontrado.

---

### DELETE /api/eventos/{id}
Deletar um evento.

**Parâmetros:**
- `id` (path, obrigatório): ID do evento (Long)

**Resposta de Sucesso (204 No Content):**
Sem corpo de resposta.

---

### PATCH /api/eventos/{id}/desativar
Desativar um evento (soft delete).

**Parâmetros:**
- `id` (path, obrigatório): ID do evento (Long)

**Resposta de Sucesso (204 No Content):**
Sem corpo de resposta.

---

## Schemas

### Membro

```json
{
  "id": "Long",
  "nome": "String (obrigatório)",
  "email": "String (obrigatório, único, formato email)",
  "telefone": "String (obrigatório)",
  "dataNascimento": "LocalDate (formato: yyyy-MM-dd)",
  "dataCadastro": "LocalDate (gerado automaticamente)",
  "modalidadePreferida": "Enum (CORRIDA | TRILHA | CICLISMO)",
  "ativo": "Boolean (padrão: true)"
}
```

**Exemplo:**
```json
{
  "id": 1,
  "nome": "João Silva",
  "email": "joao.silva@example.com",
  "telefone": "(11) 98765-4321",
  "dataNascimento": "1990-05-15",
  "dataCadastro": "2026-02-01",
  "modalidadePreferida": "CORRIDA",
  "ativo": true
}
```

---

### Evento

```json
{
  "id": "Long",
  "nome": "String (obrigatório)",
  "descricao": "String (opcional, máx. 1000 caracteres)",
  "dataHora": "LocalDateTime (obrigatório, formato: yyyy-MM-dd'T'HH:mm:ss)",
  "local": "String (obrigatório)",
  "tipoEvento": "Enum (CORRIDA | TRILHA | CICLISMO | TREINO | COMPETICAO)",
  "vagasDisponiveis": "Integer (opcional)",
  "ativo": "Boolean (padrão: true)"
}
```

**Exemplo:**
```json
{
  "id": 1,
  "nome": "Corrida Xtreme 2026",
  "descricao": "Corrida de 10km pela cidade",
  "dataHora": "2026-03-15T08:00:00",
  "local": "Parque Ibirapuera, São Paulo",
  "tipoEvento": "CORRIDA",
  "vagasDisponiveis": 100,
  "ativo": true
}
```

---

## Enumerações

### ModalidadePreferida
Modalidades disponíveis para membros:
- `CORRIDA`
- `TRILHA`
- `CICLISMO`

### TipoEvento
Tipos de eventos disponíveis:
- `CORRIDA`
- `TRILHA`
- `CICLISMO`
- `TREINO`
- `COMPETICAO`

---

## Códigos de Status HTTP

| Código | Descrição |
|--------|-----------|
| 200 | OK - Requisição bem-sucedida |
| 201 | Created - Recurso criado com sucesso |
| 204 | No Content - Requisição bem-sucedida sem conteúdo de resposta |
| 400 | Bad Request - Dados inválidos ou faltando |
| 404 | Not Found - Recurso não encontrado |
| 500 | Internal Server Error - Erro interno do servidor |

---

## CORS

O backend está configurado para aceitar requisições dos seguintes domínios:
- `http://localhost:5173` (Vite/React)
- `http://localhost:3000` (React padrão)
- `http://localhost` (Docker)
- `http://localhost:80` (Docker)

---

## Autenticação

Atualmente, a API não possui autenticação implementada. Todos os endpoints são públicos.

---

## Exemplos de Uso

### cURL

**Criar um novo membro:**
```bash
curl -X POST http://localhost:8080/api/membros \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "João Silva",
    "email": "joao.silva@example.com",
    "telefone": "(11) 98765-4321",
    "dataNascimento": "1990-05-15",
    "modalidadePreferida": "CORRIDA"
  }'
```

**Listar todos os eventos:**
```bash
curl -X GET http://localhost:8080/api/eventos
```

**Buscar evento por ID:**
```bash
curl -X GET http://localhost:8080/api/eventos/1
```

**Atualizar um membro:**
```bash
curl -X PUT http://localhost:8080/api/membros/1 \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "João Silva Santos",
    "email": "joao.silva@example.com",
    "telefone": "(11) 98765-4321",
    "dataNascimento": "1990-05-15",
    "modalidadePreferida": "TRILHA"
  }'
```

**Desativar um evento:**
```bash
curl -X PATCH http://localhost:8080/api/eventos/1/desativar
```

---

### JavaScript (Fetch API)

**Criar um novo evento:**
```javascript
fetch('http://localhost:8080/api/eventos', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json',
  },
  body: JSON.stringify({
    nome: 'Corrida Xtreme 2026',
    descricao: 'Corrida de 10km pela cidade',
    dataHora: '2026-03-15T08:00:00',
    local: 'Parque Ibirapuera, São Paulo',
    tipoEvento: 'CORRIDA',
    vagasDisponiveis: 100
  })
})
  .then(response => response.json())
  .then(data => console.log('Evento criado:', data))
  .catch(error => console.error('Erro:', error));
```

**Listar membros ativos:**
```javascript
fetch('http://localhost:8080/api/membros/ativos')
  .then(response => response.json())
  .then(data => console.log('Membros ativos:', data))
  .catch(error => console.error('Erro:', error));
```

---

### Python (Requests)

**Criar um novo membro:**
```python
import requests

url = 'http://localhost:8080/api/membros'
data = {
    'nome': 'Maria Santos',
    'email': 'maria.santos@example.com',
    'telefone': '(11) 91234-5678',
    'dataNascimento': '1995-08-20',
    'modalidadePreferida': 'TRILHA'
}

response = requests.post(url, json=data)
print(f'Status: {response.status_code}')
print(f'Resposta: {response.json()}')
```

**Buscar eventos por tipo:**
```python
import requests

url = 'http://localhost:8080/api/eventos/tipo/CORRIDA'
response = requests.get(url)

if response.status_code == 200:
    eventos = response.json()
    print(f'Encontrados {len(eventos)} eventos de corrida')
    for evento in eventos:
        print(f"- {evento['nome']} em {evento['dataHora']}")
```

---

## Banco de Dados

### Configuração
- **Tipo:** Microsoft SQL Server
- **Host:** localhost
- **Porta:** 1433
- **Database:** xtreme_db
- **Usuário:** sa
- **Senha:** XtremePass@2026

### Tabelas

**membros:**
- id (BIGINT, PK, AUTO_INCREMENT)
- nome (VARCHAR, NOT NULL)
- email (VARCHAR, NOT NULL, UNIQUE)
- telefone (VARCHAR)
- data_nascimento (DATE)
- data_cadastro (DATE)
- modalidade_preferida (VARCHAR, NOT NULL)
- ativo (BIT, DEFAULT 1)

**eventos:**
- id (BIGINT, PK, AUTO_INCREMENT)
- nome (VARCHAR, NOT NULL)
- descricao (VARCHAR(1000))
- data_hora (DATETIME, NOT NULL)
- local (VARCHAR, NOT NULL)
- tipo_evento (VARCHAR, NOT NULL)
- vagas_disponiveis (INT)
- ativo (BIT, DEFAULT 1)

---

## Execução

### Desenvolvimento Local
```bash
mvn spring-boot:run
```

### Docker
```bash
docker-compose up --build
```

A aplicação estará disponível em: `http://localhost:8080`

---

## Notas Adicionais

- Todos os endpoints retornam e aceitam JSON
- As datas seguem o formato ISO 8601
- O campo `dataCadastro` é gerado automaticamente no momento da criação do membro
- Os métodos de desativação (`PATCH /{id}/desativar`) implementam soft delete, mantendo os registros no banco
- A validação de dados é feita automaticamente pelo Spring Validation

---

## Contato e Suporte

Para mais informações ou suporte, entre em contato com a equipe de desenvolvimento.

**Versão da Documentação:** 1.0.0  
**Última Atualização:** Fevereiro de 2026

