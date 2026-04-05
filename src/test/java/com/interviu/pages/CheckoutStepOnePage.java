package com.interviu.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutStepOnePage extends BasePage {


    // --- Constructor
    public CheckoutStepOnePage(WebDriver driver) {
        super(driver);
    }

    // --- Locators
    @FindBy(id = "first-name")
    private WebElement firstNameField;

    @FindBy(id = "last-name")
    private WebElement lastNameField;

    @FindBy(id = "postal-code")
    private WebElement postalCodeField;

    @FindBy(css = "[data-test='continue']")
    private WebElement continueButton;

    @FindBy(css = "[data-test='cancel']")
    private WebElement cancelButton;

    private static final By ERROR_MESSAGE = By.cssSelector("[data-test='error']");


    // ---- Actions

    public void enterFirstName(String firstName) {
        safeType(firstNameField, firstName);
    }

    public void enterLastName(String lastName) {
        safeType(lastNameField, lastName);
    }

    public void enterPostalCode(String postalCode) {
        safeType(postalCodeField, postalCode);
    }

    public CheckoutStepOnePage fillInformation(String firstName, String lastName, String postalCode) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
        return this;
    }

    public CheckoutStepTwoPage clickContinue() {
        safeClick(continueButton);
        return new CheckoutStepTwoPage(driver);
    }

    public CheckoutStepOnePage clickContinueExpectingError() {
        safeClick(continueButton);
        return this;
    }

    public CartPage clickCancel() {
        safeClick(cancelButton);
        return new CartPage(driver);
    }


    public boolean isOnCheckoutStepOne() {
        return waitForUrlContains("checkout-step-one");
    }

    public boolean isErrorDisplayed() {
        try {
            return waitForVisibleElement(ERROR_MESSAGE).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

}
