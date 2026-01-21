# Associação Xtreme - Backend

API REST desenvolvida com Spring Boot para gerenciamento da Associação Xtreme.

## 🚀 Tecnologias

- Java 17
- Spring Boot 3.2.1
- Spring Data JPA
- Spring Web MVC
- SQL Server (Azure SQL Edge)
- Maven
- Lombok

## 📋 Pré-requisitos

- Java 17+
- Maven 3.6+
- Docker e Docker Compose (para executar com containers)
- SQL Server (local ou em nuvem)

## 🔧 Configuração

### Configurar Banco de Dados

Edite `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=xtreme_db;...
spring.datasource.username=sa
spring.datasource.password=SUA_SENHA
```

## 🐳 Executar com Docker

```bash
# Subir backend + SQL Server
docker-compose up -d

# Ver logs
docker-compose logs -f

# Parar
docker-compose down
```

A API estará disponível em: `http://localhost:8080`

## 💻 Executar Localmente (sem Docker)

```bash
# Compilar
mvn clean install

# Executar
mvn spring-boot:run
```

## 📡 Endpoints da API

### Membros
- `GET /api/membros` - Listar todos
- `GET /api/membros/ativos` - Listar ativos
- `GET /api/membros/{id}` - Buscar por ID
- `POST /api/membros` - Criar
- `PUT /api/membros/{id}` - Atualizar
- `DELETE /api/membros/{id}` - Excluir

### Eventos
- `GET /api/eventos` - Listar todos
- `GET /api/eventos/proximos` - Próximos eventos
- `GET /api/eventos/{id}` - Buscar por ID
- `POST /api/eventos` - Criar
- `PUT /api/eventos/{id}` - Atualizar
- `DELETE /api/eventos/{id}` - Excluir

## 🧪 Testar API

```bash
# Listar membros
curl http://localhost:8080/api/membros

# Listar eventos
curl http://localhost:8080/api/eventos/proximos
```

## 📁 Estrutura do Projeto

```
src/
├── main/
│   ├── java/com/xtreme/
│   │   ├── config/          # Configurações (CORS)
│   │   ├── controller/      # Controllers REST
│   │   ├── model/           # Entidades JPA
│   │   ├── repository/      # Repositórios
│   │   ├── service/         # Serviços
│   │   └── AssociacaoXtremeApplication.java
│   └── resources/
│       └── application.properties
└── test/
```

## 🔒 CORS

Por padrão, a API aceita requisições de:
- `http://localhost:5173` (Vite)
- `http://localhost:3000`
- `http://localhost`
- `http://localhost:80`

## 👨‍💻 Desenvolvimento

### Adicionar Nova Entidade

1. Criar classe em `model/`
2. Criar repository em `repository/`
3. Criar service em `service/`
4. Criar controller em `controller/`

## 📄 Licença

Associação Xtreme - 2026
