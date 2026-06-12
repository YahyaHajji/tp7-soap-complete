package com.tp7.soap.spring;

import com.tp7.soap.service.UserService;

public class SpringUserServiceClient {
    private final UserService userService;

    public SpringUserServiceClient(UserService userService) {
        this.userService = userService;
    }

    public String registerAndReadUser(int id, String name, String email) {
        userService.addUser(id, name, email);
        return userService.getUser(id);
    }
}
