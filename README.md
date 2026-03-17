# GraphQL Federation Example

A GraphQL Federation v2 example with 3 subgraphs using **Java 21**, **Quarkus**, and **SmallRye GraphQL**, composed via **Apollo Router**.

## Architecture

```
┌─────────────────────────────────┐
│     Apollo Router (:4000)       │
└──────┬──────────┬──────────┬────┘
       │          │          │
┌──────▼──┐ ┌────▼─────┐ ┌──▼───────┐
│ Movies  │ │  Users   │ │ Reviews  │
│ :8081   │ │  :8082   │ │  :8083   │
└─────────┘ └──────────┘ └──────────┘
```

### Subgraphs

| Subgraph | Port | Entities | Description |
|----------|------|----------|-------------|
| movie-subgraph | 8081 | Movie | Movies with title, director, year, genre |
| user-subgraph | 8082 | User | Users with username, email |
| review-subgraph | 8083 | Review, Movie (ext), User (ext) | Reviews linking movies and users |

## Prerequisites

### Local Development
- Java 21
- Maven 3.9+
- [Rover CLI](https://www.apollographql.com/docs/rover/getting-started/) (for supergraph composition)
- [Apollo Router](https://www.apollographql.com/docs/router/quickstart/) (for the gateway)

### Docker Development (Recommended)
- Docker
- Docker Compose
- `curl` and `jq` (for testing scripts)

## 🚀 Quick Start

### Option 1: Docker (Recommended)

```bash
# Start all services
./docker-start.sh

# Test the federation
./docker-test.sh

# Stop all services
./docker-stop.sh
```

### Option 2: Local Development

```bash
# Build the project
mvn compile

# Use provided scripts to start/stop all subgraphs
./start-subgraphs.sh    # Starts all 3 subgraphs
./stop-subgraphs.sh     # Stops all subgraphs

# Or manually start each subgraph in separate terminals
mvn quarkus:dev -pl movie-subgraph   # Terminal 1
mvn quarkus:dev -pl user-subgraph    # Terminal 2  
mvn quarkus:dev -pl review-subgraph  # Terminal 3
```

## 🐳 Running with Docker

### Automation Scripts

| Script | Description |
|--------|-------------|
| `./docker-start.sh` | Builds and starts all services with health checks |
| `./docker-stop.sh` | Stops and removes all containers |
| `./docker-test.sh` | Runs comprehensive federation tests |

### Manual Docker Commands

```bash
# Build and start all services
docker-compose up --build -d

# View logs for all services
docker-compose logs -f

# View logs for specific service
docker-compose logs -f movie-subgraph

# Check service health status
docker-compose ps

# Stop services
docker-compose down

# Rebuild specific service
docker-compose up --build movie-subgraph
```

### Docker Features

✅ **Multi-stage builds** - Optimized image sizes (build stage separate from runtime)  
✅ **Health checks** - All services include proper health endpoints (`/q/health`)  
✅ **Service dependencies** - Apollo Router waits for all subgraphs to be healthy  
✅ **Internal networking** - Services communicate via container names  
✅ **Automated startup** - Smart waiting for dependencies with health monitoring

## 🔧 Local Development

### Build

```bash
mvn compile
```

### Starting Subgraphs

#### Using Scripts (Recommended)
```bash
# Start all subgraphs in background
./start-subgraphs.sh

# Stop all background processes  
./stop-subgraphs.sh
```

#### Manual Start
Open 3 separate terminals:

```bash
# Terminal 1 - Movie subgraph
mvn quarkus:dev -pl movie-subgraph

# Terminal 2 - User subgraph
mvn quarkus:dev -pl user-subgraph

# Terminal 3 - Review subgraph
mvn quarkus:dev -pl review-subgraph
```

### Composing the Supergraph

With all 3 subgraphs running, compose the supergraph schema:

```bash
/opt/homebrew/bin/rover supergraph compose --config router/supergraph.yaml > router/supergraph.graphql
```

### Running Apollo Router

```bash
./router/router --config router/router.yaml --supergraph router/supergraph.graphql
```

## 📍 Available Endpoints

### Both Docker and Local Development

| Service | URL | Description |
|---------|-----|-------------|
| **Apollo Router (Gateway)** | http://localhost:4000 | Main federation endpoint |
| **Movie Subgraph UI** | http://localhost:8081/q/graphql-ui | Movies GraphQL playground |
| **User Subgraph UI** | http://localhost:8082/q/graphql-ui | Users GraphQL playground |
| **Review Subgraph UI** | http://localhost:8083/q/graphql-ui | Reviews GraphQL playground |

### Health Check Endpoints

| Service | Health URL | Status |
|---------|------------|--------|
| Movie Subgraph | http://localhost:8081/q/health | ✅ Available |
| User Subgraph | http://localhost:8082/q/health | ✅ Available |
| Review Subgraph | http://localhost:8083/q/health | ✅ Available |

## 🧪 Testing & Example Queries

### Automated Testing

```bash
# Run comprehensive federation tests (Docker)
./docker-test.sh

# Run GraphQL tests (Local)
./test-graphql.sh
```

### Manual Testing with curl

#### Test Gateway Health
```bash
curl -X POST http://localhost:4000/ \
  -H "Content-Type: application/json" \
  -d '{"query":"{ __typename }"}'
```

#### Test Single Review Query (Fixed)
```bash
curl -X POST http://localhost:4000/ \
  -H "Content-Type: application/json" \
  -d '{"query":"{ review(id: \"1\") { comment id movieId rating userId } }"}'
```

### GraphQL Query Examples

#### Query a single subgraph (Movies)

```graphql
{
  movies {
    id
    title
    director
    year
    genre
  }
}
```

#### Federated query (via Apollo Router)

```graphql
{
  reviews {
    id
    rating
    comment
    movie {
      title
      director
    }
    user {
      username
      email
    }
  }
}
```

#### Get a specific movie with its reviews

```graphql
{
  movie(id: "1") {
    title
    reviews {
      rating
      comment
      user {
        username
      }
    }
  }
}
```

#### Query single review (Corrected endpoint)

```graphql
{
  review(id: "1") {
    id
    comment
    rating
    movieId
    userId
  }
}
```

## 📝 Important Notes

### Endpoint Corrections
- ✅ **Correct**: Apollo Router endpoint is `/` (not `/graphql`)  
- ✅ **Correct**: Use `http://localhost:4000/` for federation queries
- ✅ **Health Checks**: All subgraphs now include `/q/health` endpoints

### Common Issues & Solutions

1. **"Subgraph errors redacted"** - Check if Apollo Router endpoint is `/` not `/graphql`
2. **Health check failures** - Ensure `quarkus-smallrye-health` dependency is included
3. **Docker networking** - Services communicate via container names in Docker Compose
