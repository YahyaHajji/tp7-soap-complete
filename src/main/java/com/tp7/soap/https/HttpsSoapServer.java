package com.tp7.soap.https;

import com.sun.net.httpserver.HttpsConfigurator;
import com.sun.net.httpserver.HttpsParameters;
import com.sun.net.httpserver.HttpsServer;
import com.tp7.soap.service.UserServiceImpl;

import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;
import javax.xml.ws.Endpoint;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.security.KeyStore;
import java.security.SecureRandom;

public class HttpsSoapServer {
    public static final String HTTPS_WSDL = "https://localhost:8443/secure-user-service?wsdl";

    public static void main(String[] args) throws Exception {
        final SSLContext sslContext = createSslContext();
        final HttpsServer httpsServer = HttpsServer.create(new InetSocketAddress(8443), 0);
        httpsServer.setHttpsConfigurator(new HttpsConfigurator(sslContext) {
            public void configure(HttpsParameters params) {
                SSLEngine engine = sslContext.createSSLEngine();
                params.setNeedClientAuth(false);
                params.setCipherSuites(engine.getEnabledCipherSuites());
                params.setProtocols(engine.getEnabledProtocols());
                SSLParameters defaultParameters = sslContext.getDefaultSSLParameters();
                params.setSSLParameters(defaultParameters);
            }
        });

        final Endpoint endpoint = Endpoint.create(new UserServiceImpl());
        endpoint.publish(httpsServer.createContext("/secure-user-service"));
        httpsServer.start();

        Runtime.getRuntime().addShutdownHook(new Thread(new Runnable() {
            public void run() {
                endpoint.stop();
                httpsServer.stop(0);
                System.out.println("TP7 HTTPS SOAP server stopped.");
            }
        }));

        System.out.println("TP7 HTTPS SOAP server started successfully.");
        System.out.println("Secure WSDL: " + HTTPS_WSDL);
        System.out.println("The certificate is self-signed, so browser/PowerShell certificate warnings are normal.");
        System.out.println("Press Ctrl+C to stop the server.");

        while (true) {
            Thread.sleep(60000L);
        }
    }

    private static SSLContext createSslContext() throws Exception {
        char[] password = "tp7soap".toCharArray();
        KeyStore keyStore = KeyStore.getInstance("JKS");
        InputStream keystoreStream = HttpsSoapServer.class.getResourceAsStream("/tp7-keystore.jks");
        if (keystoreStream == null) {
            throw new IllegalStateException("Missing HTTPS keystore resource: /tp7-keystore.jks");
        }
        try {
            keyStore.load(keystoreStream, password);
        } finally {
            keystoreStream.close();
        }

        KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
        keyManagerFactory.init(keyStore, password);

        SSLContext sslContext = SSLContext.getInstance("TLS");
        sslContext.init(keyManagerFactory.getKeyManagers(), null, new SecureRandom());
        return sslContext;
    }
}
