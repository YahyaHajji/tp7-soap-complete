# Guide complet de demonstration - TP7 SOAP

Ce guide est fait pour montrer au professeur que le TP7 SOAP fonctionne correctement, depuis le demarrage du serveur jusqu'aux tests finaux.

Projet :

```text
C:\Users\yahya\OneDrive\Desktop\S8\Java Oriente service\TP7_SOAP_Complet
```

Services exposes :

- Service SOAP principal : `UserService`
- Service SOAP version 2 : `UserServiceV2`
- Service SOAP RPC/Literal : `UserServiceRpc`

## 1. Ouvrir un terminal dans le projet

Ouvrir PowerShell, puis executer :

```powershell
cd "C:\Users\yahya\OneDrive\Desktop\S8\Java Oriente service\TP7_SOAP_Complet"
```

Verifier que les fichiers existent :

```powershell
dir
```

Vous devez voir au minimum :

```text
pom.xml
README.md
GUIDE_TP7_SOAP.md
src
target
```

## 2. Verifier Java et Maven

Executer :

```powershell
java -version
mvn -version
```

Resultat attendu :

- Java doit etre disponible.
- Maven doit etre disponible.
- Le projet est compatible avec Java 8.

Exemple de version testee :

```text
java version "1.8.0_202"
Apache Maven 3.9.16
```

## 3. Compiler et tester le projet

Avant de demarrer le serveur, montrer que le code compile et que les tests passent.

Executer :

```powershell
mvn clean test
```

Ce que cela prouve :

- La logique metier du service fonctionne.
- Les validations fonctionnent.
- Les exceptions SOAP sont gerees.
- Le token de securite est verifie.
- Les sessions fonctionnent.
- Le cache fonctionne.
- Le service V2 fonctionne.
- Le service RPC fonctionne.

Resultat attendu :

```text
Tests run: 9, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Si le professeur demande ou sont les tests, montrer :

```text
src/test/java/com/tp7/soap/service/UserServiceImplTest.java
```

## 4. Construire le projet

Executer :

```powershell
mvn package
```

Resultat attendu :

```text
BUILD SUCCESS
```

Le fichier `.jar` est genere ici :

```text
target\tp7-soap-complet-1.0.0.jar
```

## 5. Demarrer le serveur SOAP

Toujours dans le meme dossier, executer :

```powershell
java -cp target/classes com.tp7.soap.server.SoapServer
```

Resultat attendu :

```text
TP7 SOAP server started successfully.
Main WSDL : http://localhost:8090/user-service?wsdl
V2 WSDL   : http://localhost:8090/user-service-v2?wsdl
RPC WSDL  : http://localhost:8090/user-service-rpc?wsdl
Press Ctrl+C to stop the server.
```

Important :

- Ne pas fermer ce terminal.
- Le serveur doit rester ouvert pendant la demonstration.
- Pour arreter le serveur a la fin, utiliser `Ctrl+C`.

Ce que cela prouve :

- Le serveur SOAP demarre correctement.
- Les endpoints SOAP sont publies localement.
- Le projet ne depend pas de Tomcat ou GlassFish.

## 6. Verifier les WSDL dans le navigateur

Ouvrir un navigateur et tester ces trois liens.

Service principal :

```text
http://localhost:8090/user-service?wsdl
```

Service version 2 :

```text
http://localhost:8090/user-service-v2?wsdl
```

Service RPC :

```text
http://localhost:8090/user-service-rpc?wsdl
```

Resultat attendu :

- Chaque lien affiche un document XML.
- Le XML contient des balises comme `wsdl:definitions`, `wsdl:service`, `wsdl:portType` et `wsdl:binding`.

Ce que cela prouve :

- Le serveur expose vraiment des services SOAP.
- Les WSDL sont generes automatiquement.
- Les clients SOAP peuvent consommer ces services.

Verification alternative avec PowerShell :

Ouvrir un deuxieme terminal PowerShell et executer :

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

## 7. Lancer le client SOAP

Garder le serveur ouvert dans le premier terminal.

Dans un deuxieme terminal PowerShell :

```powershell
cd "C:\Users\yahya\OneDrive\Desktop\S8\Java Oriente service\TP7_SOAP_Complet"
java -cp target/classes com.tp7.soap.client.SoapClientDemo
```

Resultat attendu :

```text
[addUser] User with ID 1 added successfully.
[getUser] User with ID 1 retrieved. ID=1, Name=John Doe, Email=john@example.com
[findUser] User with ID 1 found successfully. ID=1, Name=John Doe, Email=john@example.com
[secureGetUser] Secure access granted. User with ID 1 found successfully. ID=1, Name=John Doe, Email=john@example.com
[cache-1] [CACHE MISS] User with ID 1 retrieved from memory DB. ID=1, Name=John Doe, Email=john@example.com
[cache-2] [CACHE HIT] User with ID 1 retrieved from memory DB. ID=1, Name=John Doe, Email=john@example.com
[login] Login successful. SessionID: ...
[session] Session active for user: admin
[logout] Logged out successfully.
[async] Async request accepted for user ID 1. Processing continues in background.
[v2-update] [V2] User with ID 1 updated: Name=John Updated, Email=updated@example.com
[rpc-add] [RPC] User with ID 2 added successfully.
[rpc-get] [RPC] User with ID 2 retrieved. ID=2, Name=RPC User, Email=rpc@example.com
[deleteUser] User with ID 1 removed successfully.
[expected SOAP fault] User with ID 99 does not exist.
[expected security fault] Security Error: Access denied: invalid token.
```

Ce que cela prouve :

- Le client lit les WSDL depuis le serveur.
- Le client appelle les operations SOAP.
- Les operations principales fonctionnent.
- Les erreurs SOAP sont bien recues par le client.
- La securite par token fonctionne.
- Le cache montre un premier appel `CACHE MISS`, puis un deuxieme appel `CACHE HIT`.
- Les sessions fonctionnent avec login, info session, logout.
- Le service V2 fonctionne avec `updateUser`.
- Le service RPC fonctionne avec `UserServiceRpc`.

## 8. Operations montrees pendant la demonstration

### Ajouter un utilisateur

Operation :

```text
addUser(1, "John Doe", "john@example.com")
```

Resultat :

```text
User with ID 1 added successfully.
```

### Recuperer un utilisateur

Operation :

```text
getUser(1)
```

Resultat :

```text
User with ID 1 retrieved. ID=1, Name=John Doe, Email=john@example.com
```

### Rechercher avec exception SOAP

Operation valide :

```text
findUser(1)
```

Operation invalide :

```text
findUser(99)
```

Resultat attendu pour l'utilisateur inexistant :

```text
User with ID 99 does not exist.
```

Cette erreur vient de :

```text
UserNotFoundException
```

La classe utilise :

```text
@WebFault
```

### Securite avec token

Token correct :

```text
mySecretToken123
```

Operation :

```text
secureGetUser("mySecretToken123", 1)
```

Resultat :

```text
Secure access granted.
```

Token incorrect :

```text
bad-token
```

Resultat :

```text
Security Error: Access denied: invalid token.
```

### Cache

Premier appel :

```text
[CACHE MISS]
```

Deuxieme appel :

```text
[CACHE HIT]
```

Cela montre que le service garde le resultat en cache.

### Sessions

Login :

```text
login("admin", "admin")
```

Resultat :

```text
Login successful. SessionID: ...
```

Info session :

```text
Session active for user: admin
```

Logout :

```text
Logged out successfully.
```

### Versioning

Endpoint V2 :

```text
http://localhost:8090/user-service-v2?wsdl
```

Operation :

```text
updateUser(1, "John Updated", "updated@example.com")
```

Resultat :

```text
[V2] User with ID 1 updated: Name=John Updated, Email=updated@example.com
```

### Binding RPC/Literal

Endpoint RPC :

```text
http://localhost:8090/user-service-rpc?wsdl
```

Operations :

```text
addUserRpc(...)
getUserRpc(...)
```

Resultat :

```text
[RPC] User with ID 2 added successfully.
[RPC] User with ID 2 retrieved.
```

## 9. Correspondance avec le sujet TP7

| Partie du TP | Fichier / implementation |
| --- | --- |
| Service SOAP principal | `UserService.java`, `UserServiceImpl.java` |
| Publication du serveur | `SoapServer.java` |
| Client SOAP | `SoapClientDemo.java` |
| Objet utilisateur | `User.java` |
| Exceptions SOAP | `UserNotFoundException.java` |
| Validation des entrees | `Validation.java` |
| Persistance simple | `ServiceState.java` avec `ConcurrentHashMap` |
| Securite token | `secureGetUser` |
| Sessions | `login`, `getSessionInfo`, `logout` |
| Cache | `getUserCached`, `clearCache` |
| Versioning | `UserServiceV2.java`, `UserServiceV2Impl.java` |
| RPC/Literal | `UserServiceRpc.java`, `UserServiceRpcImpl.java` |
| Tests unitaires | `UserServiceImplTest.java` |
| Documentation WSDL | URLs `?wsdl` |

## 10. Liste des exercices couverts

| Exercice | Statut | Preuve |
| --- | --- | --- |
| Creation service SOAP | Termine | WSDL principal accessible |
| Client SOAP | Termine | `SoapClientDemo` |
| Add/Get/Delete user | Termine | Sortie client + tests |
| Exceptions SOAP | Termine | `UserNotFoundException` |
| Securite token | Termine | `secureGetUser` |
| Persistance | Termine | Stockage memoire dans `ServiceState` |
| Validation | Termine | Tests invalid ID/name/email |
| Versioning | Termine | Endpoint V2 |
| SOAP bindings | Termine | Endpoint RPC/Literal |
| Tests SoapUI | Termine | Projet SoapUI pret dans `soapui/TP7-SOAP-soapui-project.xml` |
| Sessions | Termine | Login/session/logout |
| Cache | Termine | CACHE MISS puis CACHE HIT |
| REST hybride | Termine | Serveur REST local `RestUserServer` teste avec POST/GET/DELETE |
| Cloud | Prepare et verifie localement | Fichiers `cloud/Procfile`, `cloud/app.yaml`, build Maven valide |
| Docker local deployment | Termine | `Dockerfile`, image `tp7-soap`, WSDLs accessibles via port 8090 |
| Spring | Termine | Client Spring + test `SpringUserServiceClientTest` |
| Logging | Termine | Logs console du service |
| HTTPS | Termine | Serveur HTTPS SOAP `HttpsSoapServer`, WSDL verifie avec `curl.exe -k` |
| Async | Termine | `getUserAsync` |
| Tests unitaires | Termine | `mvn test` |
| Documentation WSDL | Termine | URLs WSDL |

## 11. Scenario complet a montrer au professeur

### Terminal 1

```powershell
cd "C:\Users\yahya\OneDrive\Desktop\S8\Java Oriente service\TP7_SOAP_Complet"
mvn clean test
mvn package
java -cp target/classes com.tp7.soap.server.SoapServer
```

Laisser ce terminal ouvert.

### Navigateur

Ouvrir :

```text
http://localhost:8090/user-service?wsdl
http://localhost:8090/user-service-v2?wsdl
http://localhost:8090/user-service-rpc?wsdl
```

### Terminal 2

```powershell
cd "C:\Users\yahya\OneDrive\Desktop\S8\Java Oriente service\TP7_SOAP_Complet"
java -cp target/classes com.tp7.soap.client.SoapClientDemo
```

Montrer :

- Les appels SOAP reussis.
- Le fault SOAP pour l'utilisateur inexistant.
- Le fault de securite pour token incorrect.
- Le cache miss/cache hit.
- Le login/session/logout.
- Le service V2.
- Le service RPC.

## 12. Arreter le serveur

Dans le terminal ou le serveur tourne :

```text
Ctrl+C
```

Le serveur s'arrete.

## 13. Depannage rapide

### Probleme : le port 8090 est deja utilise

Verifier :

```powershell
netstat -ano | findstr :8090
```

Arreter le processus :

```powershell
taskkill /PID <PID> /F
```

Puis relancer le serveur :

```powershell
java -cp target/classes com.tp7.soap.server.SoapServer
```

### Probleme : le client ne marche pas

Verifier que le serveur est deja lance.

Tester le WSDL :

```text
http://localhost:8090/user-service?wsdl
```

Si le WSDL ne s'ouvre pas, le serveur n'est pas demarre correctement.

### Probleme : Maven affiche une erreur

Revenir dans le bon dossier :

```powershell
cd "C:\Users\yahya\OneDrive\Desktop\S8\Java Oriente service\TP7_SOAP_Complet"
```

Relancer :

```powershell
mvn clean test
```

### Probleme : ancienne execution encore ouverte

Fermer les anciens terminaux serveur ou chercher les processus Java :

```powershell
Get-Process java
```

Arreter seulement le processus serveur concerne si necessaire :

```powershell
Stop-Process -Id <PID>
```

## 14. Conclusion a dire au professeur

Phrase simple :

```text
Le projet TP7 est fonctionnel. Les tests unitaires passent, le serveur SOAP demarre, les trois WSDL sont accessibles, le client SOAP consomme le service, et les fonctionnalites principales du TP sont demontrees : CRUD utilisateur, exceptions SOAP, securite par token, validation, sessions, cache, versioning, binding RPC et traitement asynchrone.
```
