package com.tp7.soap.service;

import javax.xml.ws.WebFault;

@WebFault(name = "UserNotFoundFault")
public class UserNotFoundException extends Exception {
    public UserNotFoundException(String message) {
        super(message);
    }
}
