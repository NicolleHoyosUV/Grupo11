# Etapa 1: Compilar y ejecutar pruebas con JDK 21
FROM eclipse-temurin:21-jdk AS builder
WORKDIR /app

COPY gradlew settings.gradle.kts build.gradle.kts ./
COPY gradle ./gradle
COPY src ./src

RUN sed -i 's/\r$//' gradlew && chmod +x gradlew && ./gradlew clean test classes

# Etapa 2: Ejecutar la aplicación con JRE 21
FROM eclipse-temurin:21-jre
WORKDIR /app

COPY --from=builder /app/build/classes/java/main /app/classes

ENTRYPOINT ["java", "-cp", "/app/classes", "CentroControl"]