FROM maven:3.9.8-eclipse-temurin-17 AS builder
WORKDIR /workspace
COPY . /workspace
RUN mvn -B -pl notification-service -am clean package -DskipTests

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=builder /workspace/notification-service/target/notification-service-1.0.0.jar /app/app.jar
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
