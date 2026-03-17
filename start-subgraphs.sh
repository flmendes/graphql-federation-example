#!/bin/bash

# Script para iniciar os subgraphs movie, user e review com H2 database
# Autor: Claude Code

echo "🚀 Iniciando subgraphs do GraphQL Federation..."

# Função para verificar se uma porta está em uso
check_port() {
    local port=$1
    if lsof -Pi :$port -sTCP:LISTEN -t >/dev/null; then
        echo "⚠️  Porta $port está em uso. Matando processo..."
        lsof -ti :$port | xargs kill -9 2>/dev/null
        sleep 1
    fi
}

# Função para iniciar um subgraph
start_subgraph() {
    local name=$1
    local port=$2
    local path=$3
    
    echo "📦 Iniciando $name na porta $port..."
    check_port $port
    
    cd "$path"
    mvn clean compile quarkus:dev -Dquarkus.http.port=$port > "../logs/$name.log" 2>&1 &
    local pid=$!
    echo "✅ $name iniciado com PID $pid"
    echo "$pid" > "../pids/$name.pid"
    
    # Voltar para o diretório raiz
    cd - > /dev/null
}

# Criar diretórios para logs e PIDs
mkdir -p logs pids

# Limpar logs anteriores
rm -f logs/*.log
rm -f pids/*.pid

echo "🧹 Limpando processos anteriores..."

# Parar processos nas portas dos subgraphs
check_port 8081  # movie-subgraph
check_port 8082  # user-subgraph  
check_port 8083  # review-subgraph

echo ""
echo "🎬 Iniciando Movie Subgraph..."
start_subgraph "movie" 8081 "movie-subgraph"

sleep 3

echo ""
echo "👤 Iniciando User Subgraph..."
start_subgraph "user" 8082 "user-subgraph"

sleep 3

echo ""
echo "⭐ Iniciando Review Subgraph..."
start_subgraph "review" 8083 "review-subgraph"

echo ""
echo "⏳ Aguardando inicialização dos subgraphs..."
sleep 10

echo ""
echo "🔍 Verificando status dos subgraphs..."

# Função para verificar se um subgraph está rodando
check_subgraph() {
    local name=$1
    local port=$2
    local url="http://localhost:$port/q/health"
    
    if curl -s -o /dev/null -w "%{http_code}" "$url" | grep -q "200"; then
        echo "✅ $name está rodando na porta $port"
    else
        echo "❌ $name não está respondendo na porta $port"
        echo "📄 Últimas linhas do log:"
        tail -5 "logs/$name.log" 2>/dev/null || echo "   Log não encontrado"
    fi
}

check_subgraph "Movie" 8081
check_subgraph "User" 8082
check_subgraph "Review" 8083

echo ""
echo "📋 URLs dos subgraphs:"
echo "   🎬 Movie:  http://localhost:8081/q/graphql-ui"
echo "   👤 User:   http://localhost:8082/q/graphql-ui"
echo "   ⭐ Review: http://localhost:8083/q/graphql-ui"

echo ""
echo "📊 Para verificar logs em tempo real:"
echo "   tail -f logs/movie.log"
echo "   tail -f logs/user.log"
echo "   tail -f logs/review.log"

echo ""
echo "🛑 Para parar todos os subgraphs:"
echo "   ./stop-subgraphs.sh"

echo ""
echo "🎉 Script concluído!"