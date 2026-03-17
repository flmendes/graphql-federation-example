#!/bin/bash

echo "🧪 Testing GraphQL Federation..."

BASE_URL="http://localhost:4000"

echo "1. Testing movies query..."
curl -s -X POST $BASE_URL/ \
  -H "Content-Type: application/json" \
  -d '{"query":"{ movies { id title director } }"}' | jq '.'

echo ""
echo "2. Testing users query..."
curl -s -X POST $BASE_URL/ \
  -H "Content-Type: application/json" \
  -d '{"query":"{ users { id username email } }"}' | jq '.'

echo ""
echo "3. Testing reviews query..."
curl -s -X POST $BASE_URL/ \
  -H "Content-Type: application/json" \
  -d '{"query":"{ reviews { id comment rating } }"}' | jq '.'

echo ""
echo "4. Testing federated query (movie with reviews)..."
curl -s -X POST $BASE_URL/ \
  -H "Content-Type: application/json" \
  -d '{"query":"{ movies { id title reviews { id comment rating user { username } } } }"}' | jq '.'

echo ""
echo "5. Testing single review query..."
curl -s -X POST $BASE_URL/ \
  -H "Content-Type: application/json" \
  -d '{"query":"{ review(id: \"1\") { id comment rating movieId userId } }"}' | jq '.'

echo ""
echo "✅ All tests completed!"