# Multi-stage build for review-subgraph
FROM maven:3.9.9-eclipse-temurin-21-alpine AS build

WORKDIR /app

# First copy parent pom and install it in local repo
COPY pom.xml .
RUN mvn install -N

# Copy module pom and resolve dependencies
COPY review-subgraph/pom.xml ./
RUN mvn dependency:resolve

# Copy source code
COPY review-subgraph/src src/

# Build the application
RUN mvn clean package -DskipTests

# Runtime stage - using Alpine JRE for smaller image
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Install wget for health checks and add non-root user
RUN apk add --no-cache wget && \
    addgroup -g 1001 -S quarkus && \
    adduser -S quarkus -u 1001 -G quarkus

# Copy the built jar
COPY --from=build /app/target/quarkus-app/ ./

# Create cache directory and set permissions
RUN mkdir -p /app/.vertx && \
    chown -R quarkus:quarkus /app

USER quarkus

# Set Vertx cache directory
ENV VERTX_CACHE_DIR_BASE=/app/.vertx

EXPOSE 8080

# Run the application
CMD ["java", "-jar", "quarkus-run.jar"]