package com.interviu.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutCompletePage  extends BasePage {

    // --- Constructor

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    // --- Locators
    @FindBy(className = "complete-header")
    private WebElement confirmationHeader;

    @FindBy(className = "complete-text")
    private WebElement confirmationText;

    @FindBy(css = "[data-test='back-to-products']")
    private WebElement backToProductsButton;

    @FindBy(className = "pony_express")
    private WebElement confirmationImage;


    // --- Actions

    public InventoryPage backToProducts() {
        safeClick(backToProductsButton);
        return new InventoryPage(driver);
    }


    public boolean isOnConfirmationPage() {
        return waitForUrlContains("checkout-complete");
    }

    public String getConfirmationHeader() {
        return confirmationHeader.getText();
    }

    public String getConfirmationText() {
        return confirmationText.getText();
    }

    public boolean isConfirmationImageDisplayed() {
        try {
            return confirmationImage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
