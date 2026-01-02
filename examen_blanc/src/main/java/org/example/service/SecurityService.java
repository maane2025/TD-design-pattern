package org.example.service;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class SecurityService {
    private static Map<String, String> users = new HashMap<>();
    private static Map<String, Set<String>> userRoles = new HashMap<>();
    private static String currentUser;

    static {
        users.put("admin", "1234");
        Set<String> roles = new HashSet<>();
        roles.add("ADMIN");
        userRoles.put("admin", roles);
    }

    public static void login(String username, String password) {
        if (password.equals(users.get(username))) {
            currentUser = username;
            System.out.println(username + " connecté.");
        } else {
            throw new SecurityException("Auth échouée");
        }
    }

    public static boolean hasRole(String role) {
        if (currentUser == null) return false;
        return userRoles.get(currentUser).contains(role);
    }
}
