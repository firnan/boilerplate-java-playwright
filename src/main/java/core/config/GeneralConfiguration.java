package core.config;

import com.microsoft.playwright.Playwright;

public class GeneralConfiguration {
    private static GeneralConfiguration instance;
    private Environment environment = Environment.STAGING;
    private Playwright playwright;

    private GeneralConfiguration() {
        // Private constructor for Singleton
    }

    public static GeneralConfiguration getInstance() {
        if (instance == null) {
            instance = new GeneralConfiguration();
            // Read environment from system property or default to STAGING
            String envProp = System.getProperty("env", "STAGING").toUpperCase();
            try {
                instance.environment = Environment.valueOf(envProp);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid environment provided, defaulting to STAGING");
            }
        }
        return instance;
    }

    public Environment getEnvironment() {
        return environment;
    }

    public void setPlaywright(Playwright playwright) {
        this.playwright = playwright;
    }

    public Playwright getPlaywright() {
        return playwright;
    }
}
