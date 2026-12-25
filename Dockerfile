# Stage 1: сборка
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /payment-gateway

COPY pom.xml ./
RUN mvn -q dependency:go-offline

COPY src ./src
RUN mvn -q package -DskipTests

# Stage 2: рантайм (только JRE)
FROM eclipse-temurin:21-jre
WORKDIR /payment-gateway

COPY --from=build /payment-gateway/target/*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]