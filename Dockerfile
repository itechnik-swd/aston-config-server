# Стадия сборки
FROM maven:3.8-openjdk-17 AS builder
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn clean package -DskipTests

# Стадия выполнения
FROM eclipse-temurin:17-jre-alpine
RUN apk update && apk add --no-cache curl && rm -rf /var/cache/apk/*
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar
RUN mkdir -p /app/config
COPY config/ /app/config/
EXPOSE 8888
ENTRYPOINT ["java", "-jar", "app.jar"]