# Docker deployment guide - TP7 SOAP

This guide shows a free local deployment using Docker. It is useful for demonstrating that the TP7 SOAP project can run as a packaged deployment, not only from the IDE or Maven terminal.

## 1. Check Docker

Open PowerShell:

```powershell
docker version
docker info
```

If the plain `docker` command behaves strangely on Windows, use Docker Desktop's full CLI path:

```powershell
& "C:\Program Files\Docker\Docker\resources\bin\docker.exe" version
& "C:\Program Files\Docker\Docker\resources\bin\docker.exe" info
```

If Docker is not found, install Docker Desktop first. If Docker is installed but `docker info` fails, open Docker Desktop and wait until the engine is running.

## 2. Go to the project

```powershell
cd "C:\Users\yahya\OneDrive\Desktop\S8\Java Oriente service\TP7_SOAP_Complet"
```

## 3. Build the Docker image

```powershell
docker build -t tp7-soap .
```

Equivalent command with the full Docker Desktop path:

```powershell
& "C:\Program Files\Docker\Docker\resources\bin\docker.exe" build -t tp7-soap .
```

Expected result:

```text
Successfully tagged tp7-soap:latest
```

What this proves:

- Docker can compile/package the project inside a container.
- The deployment does not depend on NetBeans, Tomcat, or GlassFish.

## 4. Run the SOAP server container

```powershell
docker run --rm --name tp7-soap-server -p 8090:8090 tp7-soap
```

Equivalent command with the full Docker Desktop path:

```powershell
& "C:\Program Files\Docker\Docker\resources\bin\docker.exe" run --rm --name tp7-soap-server -p 8090:8090 tp7-soap
```

Expected output:

```text
TP7 SOAP server started successfully.
Main WSDL : http://0.0.0.0:8090/user-service?wsdl
V2 WSDL   : http://0.0.0.0:8090/user-service-v2?wsdl
RPC WSDL  : http://0.0.0.0:8090/user-service-rpc?wsdl
From the host machine, open the WSDLs with http://localhost:8090/...
Press Ctrl+C to stop the server.
```

Keep this terminal open.

## 5. Verify the WSDLs from the host

Open a second PowerShell terminal:

```powershell
Invoke-WebRequest "http://localhost:8090/user-service?wsdl" -UseBasicParsing | Select-Object -ExpandProperty StatusCode
Invoke-WebRequest "http://localhost:8090/user-service-v2?wsdl" -UseBasicParsing | Select-Object -ExpandProperty StatusCode
Invoke-WebRequest "http://localhost:8090/user-service-rpc?wsdl" -UseBasicParsing | Select-Object -ExpandProperty StatusCode
```

Expected result:

```text
200
200
200
```

This exact Docker verification was tested successfully.

You can also open these URLs in a browser:

```text
http://localhost:8090/user-service?wsdl
http://localhost:8090/user-service-v2?wsdl
http://localhost:8090/user-service-rpc?wsdl
```

## 6. Test with the Java SOAP client

With the Docker container still running, use the host project classes:

```powershell
cd "C:\Users\yahya\OneDrive\Desktop\S8\Java Oriente service\TP7_SOAP_Complet"
mvn package
java -cp target/classes com.tp7.soap.client.SoapClientDemo
```

Expected result includes:

```text
[addUser] User with ID 1 added successfully.
[secureGetUser] Secure access granted.
[v2-update] [V2] User with ID 1 updated...
[rpc-add] [RPC] User with ID 2 added successfully.
[expected SOAP fault] User with ID 99 does not exist.
[expected security fault] Security Error: Access denied: invalid token.
```

## 7. Stop the container

If the container is running in the foreground, press:

```text
Ctrl+C
```

If it is running in the background:

```powershell
docker stop tp7-soap-server
```

## 8. Optional: run REST or HTTPS servers in Docker

The image also contains the REST and HTTPS classes.

REST:

```powershell
docker run --rm --name tp7-rest-server -p 8091:8091 tp7-soap java -cp target/classes com.tp7.soap.rest.RestUserServer
```

HTTPS SOAP:

```powershell
docker run --rm --name tp7-https-server -p 8443:8443 tp7-soap java -cp target/classes com.tp7.soap.https.HttpsSoapServer
```

Verify HTTPS WSDL:

```powershell
curl.exe -k https://localhost:8443/secure-user-service?wsdl
```

## 9. What to say to the professor

```text
I also containerized the TP7 SOAP project with Docker. The Docker image builds the Maven project, starts the SOAP server inside a container, exposes port 8090, and the three WSDL endpoints are accessible from the host machine. This proves a local deployment scenario similar to cloud/container deployment.
```
