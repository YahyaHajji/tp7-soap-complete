package com.tp7.soap.spring;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class SpringClientDemo {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringClientConfig.class);
        try {
            SpringUserServiceClient client = context.getBean(SpringUserServiceClient.class);
            System.out.println(client.registerAndReadUser(10, "Spring User", "spring@example.com"));
        } finally {
            context.close();
        }
    }
}
