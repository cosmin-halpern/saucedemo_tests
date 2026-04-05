package com.interviu.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage  extends BasePage{

    // --- Constructor
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    //--- Locators
    @FindBy(id = "user-name")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    private static final By ERROR_MESSAGE = By.cssSelector("[data-test='error']");


    //--- Actions


    public void enterUsername(String username) {
        safeType(usernameField, username);
    }

    public void enterPassword(String password) {
        safeType(passwordField, password);
    }

    public void clickLogin() {
        safeClick(loginButton);
    }

    /**
     * Full login flow that expects to land on inventory page.
     */
    public InventoryPage loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return new InventoryPage(driver);
    }

    /**
     * Login flow that expects to stay on login page (negative scenarios).
     */
    public void loginExpectingFailure(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public boolean isErrorDisplayed() {
        try {
            return waitForVisibleElement(ERROR_MESSAGE).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessage() {
        return waitForText(ERROR_MESSAGE);
    }

    public boolean isOnLoginPage() {
        try {
            waitForVisibleElement(By.id("login-button"));
            String url = driver.getCurrentUrl();
            return url.equals("https://www.saucedemo.com/")
                    || url.equals("https://www.saucedemo.com");
        } catch (Exception e) {
            return false;
        }
    }

}
