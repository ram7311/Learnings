# Stage 1: Build (optional if you're using multi-stage builds)
FROM maven:3.9.8-openjdk-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Run
FROM openjdk:17-jdk-slim

WORKDIR /app

# Copy the JAR file (assumes it's already built locally)
COPY target/springboot_demo_2-0.0.1-SNAPSHOT.jar app.jar

# Expose the port your app uses
EXPOSE 9000

# Add a health check for the /actuator/health endpoint
HEALTHCHECK --interval=30s --timeout=5s --start-period=10s --retries=3 \
  CMD curl --fail http://localhost:9000/actuator/health || exit 1

# Start the application
ENTRYPOINT ["java", "-jar", "app.jar"]

# To test the health check run the following command
# docker inspect --format='{{.State.Health.Status}}' my-app-container
  #'unhealthy'