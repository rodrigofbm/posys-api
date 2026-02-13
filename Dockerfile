FROM ubuntu:latest AS build

RUN apt-get update
RUN apt-get install openjdk-21-jdk -y
COPY . .

RUN apt-get install maven -y
RUN mvn -Pprod clean install

FROM eclipse-temurin:21-jdk-alpine
EXPOSE 8080
COPY --from=build /target/api-0.0.1.jar api.jar
ENTRYPOINT ["java", "-jar", "api.jar"]
