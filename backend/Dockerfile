# ---- build ----
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -q -B dependency:go-offline
COPY src ./src
RUN mvn -q -B -DskipTests package

# ---- runtime ----
FROM eclipse-temurin:21-jre
WORKDIR /app
RUN groupadd -r eim && useradd -r -g eim eim
COPY --from=build /app/target/eim-0.0.1-SNAPSHOT.jar app.jar
USER eim
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
