# Multi-stage build for the dot tutor Spring Boot backend.
# Railway (and any Docker host) uses this for a deterministic Java 21 build,
# avoiding Nixpacks JDK-version guesswork.

# ---- Build stage ----
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app

# Copy the Gradle wrapper first so the dependency layer caches across code changes.
COPY gradlew settings.gradle build.gradle ./
COPY gradle ./gradle
RUN chmod +x gradlew && ./gradlew --version --no-daemon

# Copy sources and build the executable boot jar (skip tests; CI already runs them).
COPY src ./src
RUN ./gradlew clean bootJar --no-daemon -x test

# ---- Runtime stage ----
FROM eclipse-temurin:21-jre AS runtime
WORKDIR /app

# Run as a non-root user.
RUN useradd --system --uid 1001 spring
USER spring

# Only the boot jar is produced by `bootJar`, so this glob is unambiguous.
COPY --from=build /app/build/libs/*.jar app.jar

# Spring binds to ${PORT} (Railway-injected) via application.yml; 8080 is the local default.
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
