# Build Stage
FROM openjdk:17-jdk-slim as build

WORKDIR /workspace/app

COPY gradlew .
COPY gradle gradle
COPY build.gradle .
COPY settings.gradle .

# Copy source code for all modules
COPY common /workspace/app/common
COPY services/classroom /workspace/app/services/classroom

RUN chmod +x ./gradlew
RUN ./gradlew :services:classroom:build -x test

# Package Stage
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY --from=build /workspace/app/services/classroom/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]
