package com.tp7.soap.service;

import com.tp7.soap.model.User;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

final class ServiceState {
    static final String SECRET_TOKEN = "mySecretToken123";

    private static final Map<Integer, User> USERS = new ConcurrentHashMap<Integer, User>();
    private static final Map<String, String> SESSIONS = new ConcurrentHashMap<String, String>();
    private static final Map<Integer, String> CACHE = new ConcurrentHashMap<Integer, String>();

    private ServiceState() {
    }

    static void reset() {
        USERS.clear();
        SESSIONS.clear();
        CACHE.clear();
    }

    static void saveUser(User user) {
        USERS.put(user.getId(), user);
        CACHE.remove(user.getId());
    }

    static User getUser(int id) {
        return USERS.get(id);
    }

    static boolean deleteUser(int id) {
        CACHE.remove(id);
        return USERS.remove(id) != null;
    }

    static String createSession(String username) {
        String sessionId = UUID.randomUUID().toString();
        SESSIONS.put(sessionId, username);
        return sessionId;
    }

    static String getSessionUser(String sessionId) {
        return SESSIONS.get(sessionId);
    }

    static boolean removeSession(String sessionId) {
        return SESSIONS.remove(sessionId) != null;
    }

    static String getCachedUser(int id) {
        return CACHE.get(id);
    }

    static void cacheUser(int id, String value) {
        CACHE.put(id, value);
    }

    static void clearCache() {
        CACHE.clear();
    }
}
