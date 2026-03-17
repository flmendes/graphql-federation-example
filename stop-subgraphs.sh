#!/bin/bash

# Script para parar os subgraphs movie, user e review
# Autor: Claude Code

echo "🛑 Parando subgraphs do GraphQL Federation..."

# Função para parar um subgraph
stop_subgraph() {
    local name=$1
    local port=$2
    
    echo "🔄 Parando $name..."
    
    # Tentar parar pelo PID salvo
    if [ -f "pids/$name.pid" ]; then
        local pid=$(cat "pids/$name.pid")
        if kill -0 $pid 2>/dev/null; then
            kill -15 $pid
            sleep 2
            if kill -0 $pid 2>/dev/null; then
                kill -9 $pid
            fi
            echo "✅ $name parado (PID $pid)"
        fi
        rm -f "pids/$name.pid"
    fi
    
    # Parar qualquer processo na porta
    if lsof -Pi :$port -sTCP:LISTEN -t >/dev/null; then
        echo "🔫 Matando processo na porta $port..."
        lsof -ti :$port | xargs kill -9 2>/dev/null
    fi
}

# Parar todos os subgraphs
stop_subgraph "movie" 8081
stop_subgraph "user" 8082
stop_subgraph "review" 8083

# Limpar diretórios
rm -rf pids

echo ""
echo "🧹 Verificando se as portas estão livres..."

check_port_free() {
    local port=$1
    local name=$2
    
    if lsof -Pi :$port -sTCP:LISTEN -t >/dev/null; then
        echo "⚠️  Porta $port ($name) ainda está em uso"
    else
        echo "✅ Porta $port ($name) está livre"
    fi
}

check_port_free 8081 "Movie"
check_port_free 8082 "User"
check_port_free 8083 "Review"

echo ""
echo "🎉 Todos os subgraphs foram parados!"