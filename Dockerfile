# Stage 1: Build the application
FROM maven:3.9.9-eclipse-temurin-21 AS builder

# Set working directory
WORKDIR /build

# Copy pom.xml and resolve dependencies first (great caching on Render)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source code and build the JAR
COPY src ./src
RUN mvn clean package -DskipTests --no-transfer-progress

# Stage 2: Lightweight runtime image
FROM eclipse-temurin:21-jre-alpine

# Create non-root user (Render likes this for security)
RUN addgroup -S spring && adduser -S spring -G spring

# Set working directory
WORKDIR /app

# Copy the built JAR from the builder stage
COPY --from=builder /build/target/*.jar app.jar

# Change ownership to non-root user
RUN chown -R spring:spring /app

# Switch to non-root user
USER spring

# Expose the port Render expects (you'll set PORT env var on Render dashboard)
EXPOSE 8080

# Render automatically sets PORT env var → Spring Boot reads SERVER_PORT from it
# Optional: tune JVM for Render's free/hobby tiers (low memory)
ENV JAVA_OPTS="-XX:InitialRAMPercentage=70.0 -XX:MaxRAMPercentage=70.0 -XX:+UseZGC"

# Start the app — Render will override CMD if you set a Start Command, but this works well
CMD ["sh", "-c", "exec java $JAVA_OPTS -jar app.jar"]