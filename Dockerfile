# Use a base image with Java 21 support
FROM eclipse-temurin:21-jdk-alpine

# Set work directory
WORKDIR /app

# Copy build output (you’ll build the JAR separately via Gradle)
COPY build/libs/SpringHikari-0.0.1-SNAPSHOT.jar app.jar

# Expose port
EXPOSE 8080

# Run the app
ENTRYPOINT ["java", "-jar", "app.jar"]
