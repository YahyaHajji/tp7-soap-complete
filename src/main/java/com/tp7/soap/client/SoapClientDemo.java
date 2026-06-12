package com.tp7.soap.client;

import com.tp7.soap.server.SoapServer;
import com.tp7.soap.service.UserNotFoundException;
import com.tp7.soap.service.UserService;
import com.tp7.soap.service.UserServiceRpc;
import com.tp7.soap.service.UserServiceV2;

import javax.xml.namespace.QName;
import javax.xml.ws.Service;
import java.net.URL;

public class SoapClientDemo {
    public static void main(String[] args) throws Exception {
        UserService userService = createPort(
                SoapServer.USER_SERVICE_URL + "?wsdl",
                new QName("http://service.soap.tp7.com/", "UserService"),
                new QName("http://service.soap.tp7.com/", "UserServicePort"),
                UserService.class);

        UserServiceV2 userServiceV2 = createPort(
                SoapServer.USER_SERVICE_V2_URL + "?wsdl",
                new QName("http://service.soap.tp7.com/v2", "UserServiceV2"),
                new QName("http://service.soap.tp7.com/v2", "UserServiceV2Port"),
                UserServiceV2.class);

        UserServiceRpc rpcService = createPort(
                SoapServer.USER_SERVICE_RPC_URL + "?wsdl",
                new QName("http://service.soap.tp7.com/rpc", "UserServiceRpc"),
                new QName("http://service.soap.tp7.com/rpc", "UserServiceRpcPort"),
                UserServiceRpc.class);

        print("addUser", userService.addUser(1, "John Doe", "john@example.com"));
        print("getUser", userService.getUser(1));
        print("findUser", userService.findUser(1));
        print("secureGetUser", userService.secureGetUser("mySecretToken123", 1));
        print("cache-1", userService.getUserCached(1));
        print("cache-2", userService.getUserCached(1));

        String login = userService.login("admin", "admin");
        print("login", login);
        String sessionId = login.substring(login.indexOf("SessionID: ") + "SessionID: ".length());
        print("session", userService.getSessionInfo(sessionId));
        print("logout", userService.logout(sessionId));

        print("async", userService.getUserAsync(1));
        print("v2-update", userServiceV2.updateUser(1, "John Updated", "updated@example.com"));
        print("rpc-add", rpcService.addUserRpc(2, "RPC User", "rpc@example.com"));
        print("rpc-get", rpcService.getUserRpc(2));
        print("deleteUser", userService.deleteUser(1));

        try {
            userService.findUser(99);
        } catch (UserNotFoundException e) {
            print("expected SOAP fault", e.getMessage());
        }

        try {
            userService.secureGetUser("bad-token", 1);
        } catch (UserNotFoundException e) {
            print("expected security fault", e.getMessage());
        }
    }

    private static <T> T createPort(String wsdlUrl, QName serviceName, QName portName, Class<T> portType)
            throws Exception {
        Service service = Service.create(new URL(wsdlUrl), serviceName);
        return service.getPort(portName, portType);
    }

    private static void print(String step, String message) {
        System.out.println("[" + step + "] " + message);
    }
}
