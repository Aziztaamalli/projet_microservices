# File    : Dockerfile
# Module  : firstms (candidat-service)
# Role    : Recipe to build the image ms-candidat-service:1.0.
# It has two stages. Stage 1 builds the jar file (needs Maven). Stage 2 only runs it (needs only Java).
# So Maven and the source code stay out of the final image, which makes it much smaller.

# Stage 1: build the jar
# Start from an image that already has Maven and Java 21. "build" is the name of this stage.
FROM maven:3.9-eclipse-temurin-21 AS build
# Work inside the /app folder of the image.
WORKDIR /app
# Copy only pom.xml first. Docker can then reuse the next step while pom.xml does not change.
COPY pom.xml .
# Download the libraries ahead of time. -B means batch mode: no questions and less noise.
RUN mvn -B dependency:go-offline
# Copy the source code. It changes often, so it comes after the libraries.
COPY src ./src
# Build the jar file. Tests are skipped to make the build faster.
RUN mvn -B clean package -DskipTests

# Stage 2: runtime
# Start again from a small Linux (alpine) with only the Java 21 runtime, no build tools.
FROM eclipse-temurin:21-jre-alpine
# Work inside the /app folder of the final image.
WORKDIR /app
# Take only the jar file from stage 1 and name it app.jar.
COPY --from=build /app/target/*.jar app.jar
# Say that the app listens on port 8081. This is information only; it does not open the port.
EXPOSE 8081
# Command run when the container starts. -Xmx256m limits the Java heap (object memory) to 256 MB,
# so several containers fit on one computer. Java also uses some memory outside the heap.
ENTRYPOINT ["java","-Xmx256m","-jar","app.jar"]
