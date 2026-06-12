# TP7 SOAP container deployment
#
# Build:
#   docker build -t tp7-soap .
#
# Run:
#   docker run --rm --name tp7-soap-server -p 8090:8090 tp7-soap

FROM maven:3.9.9-eclipse-temurin-8 AS build
WORKDIR /app

COPY pom.xml .
COPY src ./src
RUN mvn -q -DskipTests package

FROM eclipse-temurin:8-jre
WORKDIR /app

COPY --from=build /app/target/classes ./target/classes

EXPOSE 8090 8091 8443

CMD ["java", "-Dtp7.soap.host=0.0.0.0", "-cp", "target/classes", "com.tp7.soap.server.SoapServer"]
