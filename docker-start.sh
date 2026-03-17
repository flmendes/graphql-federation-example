#!/bin/bash

echo "🚀 Starting GraphQL Federation with Docker..."

# Build and start all services
docker-compose up --build -d

echo "⏳ Waiting for services to be healthy..."

# Wait for all services to be healthy
echo "Checking movie-subgraph health..."
while [ "$(docker-compose ps -q movie-subgraph | xargs docker inspect --format='{{.State.Health.Status}}')" != "healthy" ]; do
    echo "  Movie subgraph not ready yet..."
    sleep 2
done
echo "✅ Movie subgraph is healthy"

echo "Checking user-subgraph health..."
while [ "$(docker-compose ps -q user-subgraph | xargs docker inspect --format='{{.State.Health.Status}}')" != "healthy" ]; do
    echo "  User subgraph not ready yet..."
    sleep 2
done
echo "✅ User subgraph is healthy"

echo "Checking review-subgraph health..."
while [ "$(docker-compose ps -q review-subgraph | xargs docker inspect --format='{{.State.Health.Status}}')" != "healthy" ]; do
    echo "  Review subgraph not ready yet..."
    sleep 2
done
echo "✅ Review subgraph is healthy"

echo "Checking apollo-router health..."
while [ "$(docker-compose ps -q apollo-router | xargs docker inspect --format='{{.State.Health.Status}}')" != "healthy" ]; do
    echo "  Apollo Router not ready yet..."
    sleep 2
done
echo "✅ Apollo Router is healthy"

echo ""
echo "🎉 All services are running and healthy!"
echo ""
echo "📍 Available endpoints:"
echo "  - Apollo Router (Gateway): http://localhost:4000"
echo "  - Movie Subgraph: http://localhost:8081/q/graphql-ui"
echo "  - User Subgraph: http://localhost:8082/q/graphql-ui"
echo "  - Review Subgraph: http://localhost:8083/q/graphql-ui"
echo ""
echo "🧪 Test with:"
echo "  curl -X POST http://localhost:4000/ -H 'Content-Type: application/json' -d '{\"query\":\"{ movies { id title } }\"}'"
echo ""