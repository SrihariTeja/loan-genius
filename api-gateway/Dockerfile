FROM maven:3.9.8-eclipse-temurin-17 AS builder
WORKDIR /workspace
COPY . /workspace
RUN mvn -B -pl api-gateway -am clean package -DskipTests

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=builder /workspace/api-gateway/target/api-gateway-1.0.0.jar /app/app.jar
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
