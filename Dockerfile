# Stage 1: сборка
FROM eclipse-temurin:21-jdk AS build
WORKDIR /payment-gateaway
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
RUN ./mvnw -q dependency:go-offline
COPY payment-gateaway ./payment-gateaway
RUN ./mvnw -q package -DskipTests

# Stage 2: рантайм (только JRE, образ меньше)
FROM eclipse-temurin:21-jre
WORKDIR /payment-gateaway
COPY --from=build /payment-gateaway/target/*.jar payment-gateaway.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]