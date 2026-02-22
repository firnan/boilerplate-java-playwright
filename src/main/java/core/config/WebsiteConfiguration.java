package core.config;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import core.utils.JsonParser;

public class WebsiteConfiguration {
    public static Environment env;
    private static final GeneralConfiguration generalConfiguration = GeneralConfiguration.getInstance();
    private static WebsiteConfiguration instance;

    // Website Data
    public String baseUrl;
    public User user;

    public static WebsiteConfiguration getInstance() {
        if (instance == null) {
            env = generalConfiguration.getEnvironment();
            instance = init();
        }
        return instance;
    }

    private static WebsiteConfiguration init() {
        String fileName = "data-staging.json";
        switch (env) {
            case PRODUCTION:
                fileName = "data-production.json";
                break;
            case STAGING:
            default:
                fileName = "data-staging.json";
                break;
        }

        Gson gson = new GsonBuilder()
                .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
                .setPrettyPrinting()
                .create();

        String jsonContent = JsonParser.parseValueFromJson(fileName);
        if (jsonContent != null) {
            return gson.fromJson(jsonContent, WebsiteConfiguration.class);
        } else {
            throw new RuntimeException("Failed to load configuration file: " + fileName);
        }
    }

    public static class User {
        public String standardUser;
        public String lockedOutUser;
        public String password;
    }
}
