#build
FROM maven:3.9.4-eclipse-temurin-21 AS build
WORKDIR /todo
COPY . .
RUN mvn clean
RUN mvn package

#deploiement
FROM eclipse-temurin:21-jdk-alpine
WORKDIR backend
COPY --from=build todo/target/*.jar todo.jar
EXPOSE 6000
ENTRYPOINT ["java", "-jar", "todo.jar"]