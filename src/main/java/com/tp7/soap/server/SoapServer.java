package com.tp7.soap.server;

import com.tp7.soap.service.UserServiceImpl;
import com.tp7.soap.service.UserServiceRpcImpl;
import com.tp7.soap.service.UserServiceV2Impl;

import javax.xml.ws.Endpoint;
import java.util.ArrayList;
import java.util.List;

public class SoapServer {
    private static final String HOST = System.getProperty("tp7.soap.host", "localhost");
    public static final String BASE_URL = "http://" + HOST + ":8090";
    public static final String USER_SERVICE_URL = BASE_URL + "/user-service";
    public static final String USER_SERVICE_V2_URL = BASE_URL + "/user-service-v2";
    public static final String USER_SERVICE_RPC_URL = BASE_URL + "/user-service-rpc";

    public static void main(String[] args) throws Exception {
        final List<Endpoint> endpoints = new ArrayList<Endpoint>();
        endpoints.add(Endpoint.publish(USER_SERVICE_URL, new UserServiceImpl()));
        endpoints.add(Endpoint.publish(USER_SERVICE_V2_URL, new UserServiceV2Impl()));
        endpoints.add(Endpoint.publish(USER_SERVICE_RPC_URL, new UserServiceRpcImpl()));

        Runtime.getRuntime().addShutdownHook(new Thread(new Runnable() {
            public void run() {
                for (Endpoint endpoint : endpoints) {
                    endpoint.stop();
                }
                System.out.println("TP7 SOAP server stopped.");
            }
        }));

        System.out.println("TP7 SOAP server started successfully.");
        System.out.println("Main WSDL : " + USER_SERVICE_URL + "?wsdl");
        System.out.println("V2 WSDL   : " + USER_SERVICE_V2_URL + "?wsdl");
        System.out.println("RPC WSDL  : " + USER_SERVICE_RPC_URL + "?wsdl");
        if ("0.0.0.0".equals(HOST)) {
            System.out.println("From the host machine, open the WSDLs with http://localhost:8090/...");
        }
        System.out.println("Press Ctrl+C to stop the server.");

        while (true) {
            Thread.sleep(60000L);
        }
    }
}
