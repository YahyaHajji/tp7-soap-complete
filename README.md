# TP7 SOAP Complete

A standalone Java 8 project that demonstrates SOAP service design with JAX-WS, versioned contracts, RPC and document-style endpoints, generated clients, validation, faults, sessions, caching, testing, HTTPS, REST interoperability, Spring integration, SoapUI, Docker, and cloud deployment examples.

## Services

The embedded server publishes three WSDL endpoints:

- `http://localhost:8090/user-service?wsdl`
- `http://localhost:8090/user-service-v2?wsdl`
- `http://localhost:8090/user-service-rpc?wsdl`

The main service supports user CRUD operations, validation, custom SOAP faults, authentication sessions, secured lookup, caching, and asynchronous lookup. V2 adds user updates, while the RPC endpoint demonstrates an alternate SOAP binding style.

## Requirements

- JDK 8
- Maven 3.6+

## Build and Test

```bash
mvn clean test
mvn package
```

## Run the SOAP Demo

Start the server:

```bash
java -cp target/classes com.tp7.soap.server.SoapServer
```

In another terminal, run the client:

```bash
java -cp target/classes com.tp7.soap.client.SoapClientDemo
```

## Additional Demonstrations

REST bridge on `http://localhost:8091`:

```bash
java -cp target/classes com.tp7.soap.rest.RestUserServer
```

HTTPS SOAP server:

```bash
java -cp target/classes com.tp7.soap.https.HttpsSoapServer
```

Spring client integration is covered by the Maven test suite. SoapUI users can import `soapui/TP7-SOAP-soapui-project.xml`.

## Docker

```bash
docker build -t tp7-soap .
docker run --rm -p 8090:8090 tp7-soap
```

## Project Structure

```text
src/main/java/com/tp7/soap/
|-- client/    SOAP client demonstration
|-- https/     TLS-enabled SOAP server
|-- model/     User domain model
|-- rest/      Lightweight REST interoperability server
|-- server/    Embedded SOAP endpoint publisher
|-- service/   Contracts, implementations, validation, and state
`-- spring/    Spring client configuration and adapter
```

## Documentation

- [TP7 walkthrough](GUIDE_TP7_SOAP.md)
- [Advanced exercises](GUIDE_EXERCICES_AVANCES.md)
- [Cloud deployment](cloud/README_CLOUD.md)
- [Docker deployment](cloud/README_DOCKER_DEPLOYMENT.md)
