package com.tp7.soap.service;

import com.tp7.soap.model.User;

import javax.jws.WebService;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebService(
        serviceName = "UserService",
        portName = "UserServicePort",
        endpointInterface = "com.tp7.soap.service.UserService",
        targetNamespace = "http://service.soap.tp7.com/"
)
public class UserServiceImpl implements UserService {
    public String addUser(int id, String name, String email) {
        log("addUser called with id=" + id);
        Validation.requireValidUser(id, name, email);
        ServiceState.saveUser(new User(id, name, email));
        return "User with ID " + id + " added successfully.";
    }

    public String getUser(int id) {
        log("getUser called with id=" + id);
        Validation.requireValidId(id);
        User user = ServiceState.getUser(id);
        if (user == null) {
            return "User with ID " + id + " not found.";
        }
        return "User with ID " + id + " retrieved. " + user.describe();
    }

    public String deleteUser(int id) {
        log("deleteUser called with id=" + id);
        Validation.requireValidId(id);
        if (ServiceState.deleteUser(id)) {
            return "User with ID " + id + " removed successfully.";
        }
        return "User with ID " + id + " not found.";
    }

    public String findUser(int id) throws UserNotFoundException {
        log("findUser called with id=" + id);
        Validation.requireValidId(id);
        User user = ServiceState.getUser(id);
        if (user == null) {
            throw new UserNotFoundException("User with ID " + id + " does not exist.");
        }
        return "User with ID " + id + " found successfully. " + user.describe();
    }

    public String secureGetUser(String token, int id) throws UserNotFoundException {
        log("secureGetUser called with id=" + id);
        if (!ServiceState.SECRET_TOKEN.equals(token)) {
            throw new UserNotFoundException("Security Error: Access denied: invalid token.");
        }
        return "Secure access granted. " + findUser(id);
    }

    public String login(String username, String password) {
        log("login called for username=" + username);
        if ("admin".equals(username) && "admin".equals(password)) {
            return "Login successful. SessionID: " + ServiceState.createSession(username);
        }
        return "Login failed: invalid credentials.";
    }

    public String getSessionInfo(String sessionId) throws UserNotFoundException {
        log("getSessionInfo called");
        String username = ServiceState.getSessionUser(sessionId);
        if (username == null) {
            throw new UserNotFoundException("Session Error: Session not found or expired.");
        }
        return "Session active for user: " + username;
    }

    public String logout(String sessionId) throws UserNotFoundException {
        log("logout called");
        if (!ServiceState.removeSession(sessionId)) {
            throw new UserNotFoundException("Session Error: Session not found or expired.");
        }
        return "Logged out successfully.";
    }

    public String getUserCached(int id) {
        log("getUserCached called with id=" + id);
        Validation.requireValidId(id);
        String cached = ServiceState.getCachedUser(id);
        if (cached != null) {
            return "[CACHE HIT] " + cached;
        }
        User user = ServiceState.getUser(id);
        if (user == null) {
            return "[CACHE MISS] User with ID " + id + " not found.";
        }
        String value = "User with ID " + id + " retrieved from memory DB. " + user.describe();
        ServiceState.cacheUser(id, value);
        return "[CACHE MISS] " + value;
    }

    public String clearCache() {
        log("clearCache called");
        ServiceState.clearCache();
        return "Cache cleared successfully.";
    }

    public String getUserAsync(final int id) {
        log("getUserAsync called with id=" + id);
        Validation.requireValidId(id);
        Thread worker = new Thread(new Runnable() {
            public void run() {
                try {
                    log("Async processing started for user " + id);
                    Thread.sleep(1000L);
                    log("Async processing finished for user " + id + ": " + getUser(id));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    log("Async processing interrupted for user " + id);
                }
            }
        });
        worker.setDaemon(true);
        worker.start();
        return "Async request accepted for user ID " + id + ". Processing continues in background.";
    }

    protected void log(String message) {
        String time = new SimpleDateFormat("HH:mm:ss").format(new Date());
        System.out.println(time + " [UserService] " + message);
    }
}
