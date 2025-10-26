# Step 1: Build stage (use Maven or Gradle)
FROM maven:3.9.6-eclipse-temurin-17 AS builder
WORKDIR /app

# Copy pom.xml and dependencies first (for better caching)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source code and build
COPY src ./src
RUN mvn clean package -DskipTests

# Step 2: Runtime stage (lightweight)
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app

# Copy JAR from builder stage
COPY --from=builder /app/target/*.jar app.jar

# Expose port (same as in application.properties)
EXPOSE 8080

# Set active profile via environment variable (default = dev)
ENV SPRING_PROFILES_ACTIVE=dev

# Run application
ENTRYPOINT ["java", "-jar", "app.jar"]
