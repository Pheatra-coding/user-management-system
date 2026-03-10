package com.usermanagement.common.constants;

public final class AppConstants {

    private AppConstants() {} // prevent instantiation

    // Roles
    public static final String ROLE_ADMIN = "ADMIN";
    public static final String ROLE_USER = "USER";

    // JWT
    public static final String JWT_HEADER = "Authorization";
    public static final String TOKEN_PREFIX = "Bearer ";

    // Default Password
    public static final String DEFAULT_PASSWORD = "ChangeMe123!";

    // Error messages
    public static final String USER_NOT_FOUND = "User not found";
    public static final String ROLE_NOT_FOUND = "Role not found";

    // Others
    public static final String DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";
}
