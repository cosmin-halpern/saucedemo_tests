package com.interviu.config;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverConfig {

    private DriverConfig() {}

    public static WebDriver createDriver(){
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        if (isHeadless()){
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--window-size=1920,1080");
        }

        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-extensions");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--password-store=basic");
        options.addArguments("--disable-features=PasswordLeakDetection,SafeBrowsingEnhancedProtection");
        options.setExperimentalOption("prefs", java.util.Map.of(
                "credentials_enable_service", false,
                "profile.password_manager_enabled", false,
                "profile.password_manager_leak_detection", false
        ));

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        return driver;
    }

    private static boolean isHeadless(){
        return Boolean.parseBoolean(System.getProperty("headless", "false"));
    }
}
