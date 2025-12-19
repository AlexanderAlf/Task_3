package config;

public class TestConfig {
    public static final String BASE_URL = "https://stellarburgers.education-services.ru";
    public static final String API_URL = BASE_URL + "/api";

    public static final long DEFAULT_TIMEOUT = 10;
    public static final long SHORT_TIMEOUT = 5;

    public static final String REGISTER_ENDPOINT = "/auth/register";
    public static final String LOGIN_ENDPOINT = "/auth/login";
    public static final String USER_ENDPOINT = "/auth/user";
    public static final String LOGOUT_ENDPOINT = "/auth/logout";
}