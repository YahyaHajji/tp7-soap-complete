package com.tp7.soap.service;

import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;

@WebService(name = "UserServiceV2", targetNamespace = "http://service.soap.tp7.com/v2")
@SOAPBinding(style = SOAPBinding.Style.DOCUMENT, use = SOAPBinding.Use.LITERAL)
public interface UserServiceV2 extends UserService {
    @WebMethod
    String updateUser(int id, String name, String email) throws UserNotFoundException;
}
