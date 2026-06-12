package com.tp7.soap.service;

import javax.jws.WebService;

@WebService(
        serviceName = "UserServiceRpc",
        portName = "UserServiceRpcPort",
        endpointInterface = "com.tp7.soap.service.UserServiceRpc",
        targetNamespace = "http://service.soap.tp7.com/rpc"
)
public class UserServiceRpcImpl implements UserServiceRpc {
    private final UserServiceImpl delegate = new UserServiceImpl();

    public String addUserRpc(int id, String name, String email) {
        return "[RPC] " + delegate.addUser(id, name, email);
    }

    public String getUserRpc(int id) {
        return "[RPC] " + delegate.getUser(id);
    }
}
