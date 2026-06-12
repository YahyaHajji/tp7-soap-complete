package com.tp7.soap.service;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class UserServiceImplTest {
    private UserServiceImpl service;

    @Before
    public void setUp() {
        ServiceState.reset();
        service = new UserServiceImpl();
    }

    @Test
    public void addGetAndDeleteUser() {
        assertTrue(service.addUser(1, "John Doe", "john@example.com").contains("added successfully"));
        assertTrue(service.getUser(1).contains("John Doe"));
        assertTrue(service.deleteUser(1).contains("removed successfully"));
        assertTrue(service.getUser(1).contains("not found"));
    }

    @Test
    public void rejectsInvalidInputs() {
        assertInvalid(new Runnable() {
            public void run() {
                service.addUser(-1, "John Doe", "john@example.com");
            }
        }, "positive integer");

        assertInvalid(new Runnable() {
            public void run() {
                service.addUser(1, "", "john@example.com");
            }
        }, "Name");

        assertInvalid(new Runnable() {
            public void run() {
                service.addUser(1, "John Doe", "not-an-email");
            }
        }, "email");
    }

    @Test
    public void findUserRaisesSoapFaultStyleException() throws Exception {
        service.addUser(1, "John Doe", "john@example.com");
        assertTrue(service.findUser(1).contains("found successfully"));

        try {
            service.findUser(99);
            fail("Expected UserNotFoundException");
        } catch (UserNotFoundException e) {
            assertTrue(e.getMessage().contains("does not exist"));
        }
    }

    @Test
    public void secureGetUserChecksToken() throws Exception {
        service.addUser(1, "John Doe", "john@example.com");
        assertTrue(service.secureGetUser("mySecretToken123", 1).contains("Secure access granted"));

        try {
            service.secureGetUser("bad-token", 1);
            fail("Expected security exception");
        } catch (UserNotFoundException e) {
            assertTrue(e.getMessage().contains("invalid token"));
        }
    }

    @Test
    public void managesSessions() throws Exception {
        String login = service.login("admin", "admin");
        assertTrue(login.contains("Login successful"));
        String sessionId = login.substring(login.indexOf("SessionID: ") + "SessionID: ".length());

        assertTrue(service.getSessionInfo(sessionId).contains("admin"));
        assertTrue(service.logout(sessionId).contains("Logged out"));

        try {
            service.getSessionInfo(sessionId);
            fail("Expected expired session exception");
        } catch (UserNotFoundException e) {
            assertTrue(e.getMessage().contains("Session Error"));
        }
    }

    @Test
    public void cacheShowsMissThenHitThenClear() {
        service.addUser(1, "John Doe", "john@example.com");
        assertTrue(service.getUserCached(1).contains("[CACHE MISS]"));
        assertTrue(service.getUserCached(1).contains("[CACHE HIT]"));
        assertTrue(service.clearCache().contains("Cache cleared"));
        assertTrue(service.getUserCached(1).contains("[CACHE MISS]"));
    }

    @Test
    public void asyncRequestReturnsImmediately() {
        service.addUser(1, "John Doe", "john@example.com");
        assertTrue(service.getUserAsync(1).contains("Async request accepted"));
    }

    @Test
    public void v2UpdatesExistingUser() throws Exception {
        UserServiceV2Impl v2 = new UserServiceV2Impl();
        v2.addUser(1, "John Doe", "john@example.com");
        assertTrue(v2.updateUser(1, "John Updated", "updated@example.com").contains("[V2]"));
        assertTrue(v2.getUser(1).contains("John Updated"));
    }

    @Test
    public void rpcEndpointDelegatesToServiceBehavior() {
        UserServiceRpcImpl rpc = new UserServiceRpcImpl();
        assertTrue(rpc.addUserRpc(2, "RPC User", "rpc@example.com").contains("[RPC]"));
        assertTrue(rpc.getUserRpc(2).contains("RPC User"));
    }

    private void assertInvalid(Runnable runnable, String expectedText) {
        try {
            runnable.run();
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains(expectedText));
        }
    }
}
