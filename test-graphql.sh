#!/bin/bash

# Script para testar os endpoints GraphQL dos subgraphs
# Autor: Claude Code

echo "🧪 Testando endpoints GraphQL dos subgraphs..."

# Função para testar GraphQL
test_graphql() {
    local name=$1
    local port=$2
    local query='{"query":"{ __schema { queryType { name } } }"}'
    
    echo "📡 Testando $name (porta $port)..."
    
    local response=$(curl -s -X POST \
        -H "Content-Type: application/json" \
        -d "$query" \
        "http://localhost:$port/graphql")
    
    if echo "$response" | grep -q "queryType"; then
        echo "✅ $name GraphQL está funcionando!"
        
        # Teste específico para cada subgraph
        case $name in
            "Movie")
                local movies_query='{"query":"{ movies { id title } }"}'
                local movies_response=$(curl -s -X POST \
                    -H "Content-Type: application/json" \
                    -d "$movies_query" \
                    "http://localhost:$port/graphql")
                
                if echo "$movies_response" | grep -q "title"; then
                    echo "   📽️  Query movies funcionando"
                else
                    echo "   ❌ Query movies com problema"
                fi
                ;;
            "User")
                local users_query='{"query":"{ users { id name } }"}'
                local users_response=$(curl -s -X POST \
                    -H "Content-Type: application/json" \
                    -d "$users_query" \
                    "http://localhost:$port/graphql")
                
                if echo "$users_response" | grep -q "name"; then
                    echo "   👤 Query users funcionando"
                else
                    echo "   ❌ Query users com problema"
                fi
                ;;
            "Review")
                local reviews_query='{"query":"{ reviews { id comment rating } }"}'
                local reviews_response=$(curl -s -X POST \
                    -H "Content-Type: application/json" \
                    -d "$reviews_query" \
                    "http://localhost:$port/graphql")
                
                if echo "$reviews_response" | grep -q "comment"; then
                    echo "   ⭐ Query reviews funcionando"
                    # Mostrar quantas reviews foram retornadas
                    local review_count=$(echo "$reviews_response" | grep -o '"id"' | wc -l | tr -d ' ')
                    echo "   📊 $review_count reviews encontradas"
                else
                    echo "   ❌ Query reviews com problema"
                fi
                ;;
        esac
        
    elif echo "$response" | grep -q "errors"; then
        echo "❌ $name GraphQL retornou erros:"
        echo "$response" | jq -r '.errors[].message' 2>/dev/null || echo "$response"
    else
        echo "❌ $name GraphQL não está respondendo corretamente"
        echo "Response: $response"
    fi
    echo ""
}

# Testar cada subgraph
test_graphql "Movie" 8081
test_graphql "User" 8082  
test_graphql "Review" 8083

echo "🎯 Para acessar as interfaces GraphQL:"
echo "   http://localhost:8081/q/graphql-ui (Movie)"
echo "   http://localhost:8082/q/graphql-ui (User)"
echo "   http://localhost:8083/q/graphql-ui (Review)"