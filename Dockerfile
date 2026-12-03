# Étape 1 : compiler l'app avec Maven
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -q package -DskipTests

# Étape 2 : image finale légère, juste Java + le .jar
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
RUN apk upgrade --no-cache
RUN addgroup -S app && adduser -S app -G app
COPY --from=build /app/target/*.jar app.jar
USER app
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]