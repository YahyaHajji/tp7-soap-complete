# Cloud deployment preparation

This folder contains simple cloud deployment descriptors that show how the TP7 SOAP server can be launched by a Java-capable cloud platform.

## Files

- `Procfile`: compatible with platforms that use a process declaration such as Heroku-style runtimes.
- `app.yaml`: example Google App Engine style runtime declaration.

## Local verification

The cloud artifact is verified locally with:

```powershell
mvn package
java -cp target/classes com.tp7.soap.server.SoapServer
```

Actual deployment requires a cloud account, a configured CLI, and provider credentials.
