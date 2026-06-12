package com.tp7.soap.service;

import com.tp7.soap.model.User;

import javax.jws.WebService;

@WebService(
        serviceName = "UserServiceV2",
        portName = "UserServiceV2Port",
        endpointInterface = "com.tp7.soap.service.UserServiceV2",
        targetNamespace = "http://service.soap.tp7.com/v2"
)
public class UserServiceV2Impl extends UserServiceImpl implements UserServiceV2 {
    public String updateUser(int id, String name, String email) throws UserNotFoundException {
        log("updateUser V2 called with id=" + id);
        Validation.requireValidUser(id, name, email);
        if (ServiceState.getUser(id) == null) {
            throw new UserNotFoundException("User with ID " + id + " does not exist.");
        }
        ServiceState.saveUser(new User(id, name, email));
        return "[V2] User with ID " + id + " updated: Name=" + name + ", Email=" + email;
    }
}
