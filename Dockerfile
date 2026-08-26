# --- Build stage ---
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY ChatServer.java .
RUN mkdir -p src/main/java && mv ChatServer.java src/main/java/
RUN mvn -q clean package

# --- Run stage ---
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/target/chat-server.jar app.jar

# Render sets $PORT automatically; the app reads it via System.getenv("PORT")
EXPOSE 10000
CMD ["java", "-jar", "app.jar"]
