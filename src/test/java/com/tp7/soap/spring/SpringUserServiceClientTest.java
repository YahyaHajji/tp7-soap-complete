package com.tp7.soap.spring;

import org.junit.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.Assert.assertTrue;

public class SpringUserServiceClientTest {
    @Test
    public void springContextCreatesClientBean() {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringClientConfig.class);
        try {
            SpringUserServiceClient client = context.getBean(SpringUserServiceClient.class);
            String result = client.registerAndReadUser(20, "Spring Test", "spring.test@example.com");
            assertTrue(result.contains("Spring Test"));
        } finally {
            context.close();
        }
    }
}
