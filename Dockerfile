# Multi Stage
# Stage 1 : Build into .jar
# Prepare Maven (Tag this stage as builder)
FROM maven:3.9.9-eclipse-temurin-21 AS builder

# Prepare Source Code in Container (Change directory to /app folder)
WORKDIR /app

# Copy local code to Container (Copy all of current directory to /app directory)
COPY . /app

# mvn clean package -Dskiptest
RUN mvn clean package -DskipTests

# Stage 2 : Run .jar
# Prepare JRE Images to run .jar file (Use eclipse-temurin or other eclipse file as image for JDK or Java file)
FROM eclipse-temurin:21-jre-alpine

# Prepare folder to contain the running app (Working directory between stage 1 and 2 is different)
WORKDIR /app

# Prepare .jar file to run (Copy file .jar from builder and paste to current /app directory with name simple-api.jar)
COPY --from=builder /app/target/*.jar cinematch-v1.jar

# Execute using CMD to run command in Command Prompt
ENTRYPOINT ["java", "-jar", "/app/cinematch-v1.jar"]
