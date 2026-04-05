package com.interviu.utils;

import com.interviu.config.DriverConfig;
import com.interviu.config.TestConstants;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {


    private final ThreadLocal<WebDriver> driverHolder = new ThreadLocal<>();

    protected WebDriver getDriver() {
        return driverHolder.get();
    }

    @BeforeMethod(alwaysRun = true)
    public void setUpDriver() {
        WebDriver driver = DriverConfig.createDriver();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TestConstants.PAGE_LOAD_TIMEOUT));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        driverHolder.set(driver);
        driver.get(TestConstants.BASE_URL);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDownDriver(ITestResult result) {
        WebDriver driver = driverHolder.get();
        if (driver != null) {
            driver.quit();
            driverHolder.remove();
        }
    }
}
