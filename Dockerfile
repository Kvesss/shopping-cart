FROM maven:3.9.11 AS build

RUN mkdir /app
COPY . /app
WORKDIR /app
RUN mvn clean package


FROM openjdk:21-jdk-slim

RUN mkdir /app
COPY --from=build /app/target/shopping-cart-*.jar /app/app.jar
WORKDIR /app
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
