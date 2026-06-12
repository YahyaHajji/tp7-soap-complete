# Guide des exercices avances maintenant realises

Ce fichier complete `GUIDE_TP7_SOAP.md` pour les exercices qui etaient auparavant marques `Possible` ou `Conceptuel`.

## 1. Tests SoapUI

Fichier cree :

```text
soapui\TP7-SOAP-soapui-project.xml
```

Demonstration :

1. Demarrer le serveur SOAP principal :

```powershell
java -cp target/classes com.tp7.soap.server.SoapServer
```

2. Ouvrir SoapUI.
3. Importer le fichier :

```text
C:\Users\yahya\OneDrive\Desktop\S8\Java Oriente service\TP7_SOAP_Complet\soapui\TP7-SOAP-soapui-project.xml
```

4. Executer les requetes `addUser` et `findUser`.

Note : SoapUI n'est pas installe dans le terminal actuel, donc le fichier projet est fourni et verifie comme livrable importable.

## 2. REST hybride

Serveur REST cree :

```text
src/main/java/com/tp7/soap/rest/RestUserServer.java
```

Demarrer le serveur REST :

```powershell
java -cp target/classes com.tp7.soap.rest.RestUserServer
```

Tester dans un autre terminal :

```powershell
Invoke-WebRequest "http://localhost:8091/rest/users?id=3&name=Rest%20User&email=rest@example.com" -Method Post -UseBasicParsing
Invoke-WebRequest "http://localhost:8091/rest/users/3" -UseBasicParsing
Invoke-WebRequest "http://localhost:8091/rest/users/3" -Method Delete -UseBasicParsing
```

Resultats verifies :

```text
{"created":"User with ID 3 added successfully."}
{"result":"User with ID 3 retrieved. ID=3, Name=Rest User, Email=rest@example.com"}
{"deleted":"User with ID 3 removed successfully."}
```

## 3. Spring integration

Fichiers crees :

```text
src/main/java/com/tp7/soap/spring/SpringClientConfig.java
src/main/java/com/tp7/soap/spring/SpringUserServiceClient.java
src/main/java/com/tp7/soap/spring/SpringClientDemo.java
src/test/java/com/tp7/soap/spring/SpringUserServiceClientTest.java
```

Tester :

```powershell
mvn test
```

Preuve :

```text
Tests run: 10, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Ce test prouve que Spring cree le bean client et que ce client consomme le service via l'interface `UserService`.

## 4. HTTPS SOAP

Fichiers crees :

```text
src/main/java/com/tp7/soap/https/HttpsSoapServer.java
src/main/resources/tp7-keystore.jks
```

Demarrer le serveur HTTPS :

```powershell
java -cp target/classes com.tp7.soap.https.HttpsSoapServer
```

Tester le WSDL HTTPS :

```powershell
curl.exe -k https://localhost:8443/secure-user-service?wsdl
```

Resultat verifie :

```text
HTTP/1.1 200 OK
```

Le certificat est auto-signe. L'option `-k` est donc normale pour une demonstration locale.

## 5. Cloud deployment

Fichiers crees :

```text
cloud\Procfile
cloud\app.yaml
cloud\README_CLOUD.md
```

Verification locale :

```powershell
mvn package
java -cp target/classes com.tp7.soap.server.SoapServer
```

Statut honnete pour le professeur :

```text
Le projet est prepare pour un deploiement cloud avec des fichiers de configuration. Le deploiement reel necessite un compte cloud, un CLI configure et des identifiants fournisseur.
```

## 6. Docker local deployment

Fichiers crees :

```text
Dockerfile
.dockerignore
cloud\README_DOCKER_DEPLOYMENT.md
```

Build de l'image :

```powershell
docker build -t tp7-soap .
```

Demarrer le serveur SOAP dans Docker :

```powershell
docker run --rm --name tp7-soap-server -p 8090:8090 tp7-soap
```

Tester depuis Windows :

```powershell
Invoke-WebRequest "http://localhost:8090/user-service?wsdl" -UseBasicParsing | Select-Object -ExpandProperty StatusCode
Invoke-WebRequest "http://localhost:8090/user-service-v2?wsdl" -UseBasicParsing | Select-Object -ExpandProperty StatusCode
Invoke-WebRequest "http://localhost:8090/user-service-rpc?wsdl" -UseBasicParsing | Select-Object -ExpandProperty StatusCode
```

Resultat attendu :

```text
200
200
200
```

Verification effectuee :

```text
Docker image tp7-soap built successfully.
Container tp7-soap-server started successfully.
The three WSDL URLs returned HTTP 200.
SoapClientDemo ran successfully against the Docker container.
```

Guide detaille :

```text
cloud\README_DOCKER_DEPLOYMENT.md
```
