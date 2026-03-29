# Stage 1: Build stage
FROM eclipse-temurin:17-jdk-alpine AS build
WORKDIR /app

# 1. Copy the Gradle wrapper and root configuration files
COPY gradlew .
COPY gradle gradle
COPY build.gradle .
COPY settings.gradle .

# 2. Copy the build files for ONLY this specific module (and any shared modules)
# This allows Docker to cache dependencies for this module
COPY services/auth-service/build.gradle services/auth-service/

# 3. Download dependencies (this layer is cached unless build.gradle changes)
RUN ./gradlew :services:auth-service:dependencies --no-daemon || return 0

# 4. Copy the actual source code for this module
COPY services/auth-service/src services/auth-service/src

# 5. Build only the specific module's JAR
RUN ./gradlew :services:auth-service:bootJar -x test --no-daemon

# Stage 2: Runtime stage
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Security: Create a non-root user
RUN addgroup -S vextauser && adduser -S vextauser -G vextauser
USER vextauser

# 6. Copy the built jar from the build stage
# The path reflects the multi-module build output directory
COPY --from=build /app/services/auth-service/build/libs/*.jar app.jar

EXPOSE 8582

ENTRYPOINT ["java", \
            "-XX:+UseContainerSupport", \
            "-XX:MaxRAMPercentage=75.0", \
            "-Djava.security.egd=file:/dev/./urandom", \
            "-jar", "app.jar"]