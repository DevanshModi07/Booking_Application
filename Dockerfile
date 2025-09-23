# Stage 1: Build the app with Maven (has mvn)
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app

# Copy only what we need first to leverage Docker cache
COPY pom.xml .
COPY src ./src

RUN mvn -B -DskipTests clean package

# Stage 2: Lightweight runtime
FROM eclipse-temurin:17-jdk-jammy
WORKDIR /app

# Copy the built jar from the build stage
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
