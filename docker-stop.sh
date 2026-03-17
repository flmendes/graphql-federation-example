#!/bin/bash

echo "🛑 Stopping GraphQL Federation services..."

# Stop and remove all containers
docker-compose down

echo "✅ All services stopped successfully!"