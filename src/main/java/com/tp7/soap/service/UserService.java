package com.tp7.soap.service;

import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;

@WebService(name = "UserService", targetNamespace = "http://service.soap.tp7.com/")
@SOAPBinding(style = SOAPBinding.Style.DOCUMENT, use = SOAPBinding.Use.LITERAL)
public interface UserService {
    @WebMethod
    String addUser(int id, String name, String email);

    @WebMethod
    String getUser(int id);

    @WebMethod
    String deleteUser(int id);

    @WebMethod
    String findUser(int id) throws UserNotFoundException;

    @WebMethod
    String secureGetUser(String token, int id) throws UserNotFoundException;

    @WebMethod
    String login(String username, String password);

    @WebMethod
    String getSessionInfo(String sessionId) throws UserNotFoundException;

    @WebMethod
    String logout(String sessionId) throws UserNotFoundException;

    @WebMethod
    String getUserCached(int id);

    @WebMethod
    String clearCache();

    @WebMethod
    String getUserAsync(int id);
}
