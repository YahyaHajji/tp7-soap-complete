package com.tp7.soap.service;

import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;

@WebService(name = "UserServiceRpc", targetNamespace = "http://service.soap.tp7.com/rpc")
@SOAPBinding(style = SOAPBinding.Style.RPC, use = SOAPBinding.Use.LITERAL)
public interface UserServiceRpc {
    @WebMethod
    String addUserRpc(int id, String name, String email);

    @WebMethod
    String getUserRpc(int id);
}
