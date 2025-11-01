FROM maven:3.9.5-eclipse-temurin-17 AS build
WORKDIR /workspace

# copy maven files and source
COPY pom.xml .
COPY src ./src

# build the application
RUN mvn -B -DskipTests package

FROM eclipse-temurin:17-jre
WORKDIR /app

# copy fat jar from build stage
COPY --from=build /workspace/target/customerservicehexa-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
