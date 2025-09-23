# Use a Java 17 JDK base image
FROM eclipse-temurin:17-jdk-jammy

# Install CA certificates so Java can validate MongoDB Atlas SSL
RUN apt-get update && \
    apt-get install -y ca-certificates && \
    rm -rf /var/lib/apt/lists/*

# Set working directory
WORKDIR /app

# Copy the Spring Boot fat jar
COPY target/app.jar /app/app.jar

# Expose port (optional, Railway automatically maps PORT env variable)
EXPOSE 8080

# Run the Spring Boot application
CMD ["java", "-jar", "app.jar"]
