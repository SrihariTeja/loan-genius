FROM maven:3.9.8-eclipse-temurin-17 AS builder
WORKDIR /workspace
COPY . /workspace
RUN mvn -B -pl search-service -am clean package -DskipTests

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=builder /workspace/search-service/target/search-service-1.0.0.jar /app/app.jar
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
