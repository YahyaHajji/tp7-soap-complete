package com.tp7.soap.spring;

import com.tp7.soap.service.UserService;
import com.tp7.soap.service.UserServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringClientConfig {
    @Bean
    public UserService userService() {
        return new UserServiceImpl();
    }

    @Bean
    public SpringUserServiceClient springUserServiceClient(UserService userService) {
        return new SpringUserServiceClient(userService);
    }
}
