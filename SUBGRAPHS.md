# GraphQL Federation Subgraphs

Este projeto contém três subgraphs que compõem a arquitetura Apollo Federation:

## 🏗️ Arquitetura

- **Movie Subgraph** (porta 8081) - Gerencia dados de filmes
- **User Subgraph** (porta 8082) - Gerencia dados de usuários  
- **Review Subgraph** (porta 8083) - Gerencia avaliações de filmes

Todos os subgraphs utilizam:
- **Quarkus** como framework
- **H2 Database** para persistência (in-memory)
- **Hibernate ORM com Panache** para acesso aos dados
- **SmallRye GraphQL** para Apollo Federation v2

## 🚀 Scripts de Controle

### Iniciar todos os subgraphs
```bash
./start-subgraphs.sh
```

### Parar todos os subgraphs
```bash
./stop-subgraphs.sh
```

## 📋 URLs dos Serviços

### GraphQL UIs
- Movie: http://localhost:8081/q/graphql-ui
- User: http://localhost:8082/q/graphql-ui  
- Review: http://localhost:8083/q/graphql-ui

### GraphQL Schemas
- Movie: http://localhost:8081/q/graphql/schema.graphql
- User: http://localhost:8082/q/graphql/schema.graphql
- Review: http://localhost:8083/q/graphql/schema.graphql

### Health Checks
- Movie: http://localhost:8081/q/health
- User: http://localhost:8082/q/health
- Review: http://localhost:8083/q/health

## 📊 Monitoramento

### Verificar logs em tempo real
```bash
# Movie subgraph
tail -f logs/movie.log

# User subgraph  
tail -f logs/user.log

# Review subgraph
tail -f logs/review.log
```

### Verificar status das portas
```bash
# Verificar se as portas estão em uso
lsof -i :8081  # Movie
lsof -i :8082  # User
lsof -i :8083  # Review
```

## 🛠️ Execução Manual

Se preferir iniciar os subgraphs manualmente:

```bash
# Movie Subgraph
cd movie-subgraph
mvn clean compile quarkus:dev -Dquarkus.http.port=8081

# User Subgraph
cd user-subgraph  
mvn clean compile quarkus:dev -Dquarkus.http.port=8082

# Review Subgraph
cd review-subgraph
mvn clean compile quarkus:dev -Dquarkus.http.port=8083
```

## 🗄️ Banco de Dados

Cada subgraph usa seu próprio banco H2 in-memory com:
- **Auto DDL**: Criação automática de tabelas
- **Data Initialization**: Dados de exemplo inseridos automaticamente
- **Dev Mode**: Reinicialização automática do banco ao reiniciar o app

### Dados de Exemplo

**Movies**: 7 filmes populares (Godfather, Dark Knight, etc.)
**Users**: 5 usuários de exemplo
**Reviews**: 8 avaliações conectando filmes e usuários

## 🔧 Troubleshooting

### Porta em uso
Se uma porta estiver ocupada:
```bash
# Identificar processo
lsof -i :808X

# Matar processo
kill -9 <PID>
```

### Limpar ambiente
```bash
./stop-subgraphs.sh
rm -rf logs/ pids/
```

### Logs de erro
Os logs detalhados ficam em:
- `logs/movie.log`
- `logs/user.log` 
- `logs/review.log`

## 🎯 Próximos Passos

1. **Apollo Router**: Configure o router para combinar os subgraphs
2. **Federation Testing**: Teste queries federadas entre subgraphs
3. **Monitoring**: Configure observabilidade e métricas
4. **Production**: Configure para ambiente de produção