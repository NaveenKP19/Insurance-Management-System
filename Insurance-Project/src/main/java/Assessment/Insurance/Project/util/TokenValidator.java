package Assessment.Insurance.Project.util;

import Assessment.Insurance.Project.enums.Role;

public class TokenValidator {

    private static final String ADMIN_TOKEN = "ADMIN123";
    private static final String AGENT_TOKEN = "AGENT123";

    private TokenValidator() {
        // Prevent instantiation
    }

    public static Role validateToken(String token) {

        if (token == null || token.isBlank()) {
            return null;
        }

        if (ADMIN_TOKEN.equals(token)) {
            return Role.ADMIN;
        }

        if (AGENT_TOKEN.equals(token)) {
            return Role.AGENT;
        }

        return null;
    }
}