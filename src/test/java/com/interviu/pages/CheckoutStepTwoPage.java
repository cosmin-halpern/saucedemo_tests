package com.interviu.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CheckoutStepTwoPage  extends BasePage{

    // -- Constructor
    public CheckoutStepTwoPage(WebDriver driver) {
        super(driver);
    }


    // --- Locators
    @FindBy(className = "summary_info")
    private WebElement summaryInfo;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> summaryItemNames;

    @FindBy(className = "summary_subtotal_label")
    private WebElement subtotalLabel;

    @FindBy(className = "summary_tax_label")
    private WebElement taxLabel;

    @FindBy(className = "summary_total_label")
    private WebElement totalLabel;

    @FindBy(css = "[data-test='finish']")
    private WebElement finishButton;

    @FindBy(css = "[data-test='cancel']")
    private WebElement cancelButton;

    @FindBy(className = "cart_item")
    private List<WebElement> orderItems;


    //--- actions

    public CheckoutCompletePage clickFinish() {
        safeClick(finishButton);
        return new CheckoutCompletePage(driver);
    }

    public InventoryPage clickCancel() {
        safeClick(cancelButton);
        return new InventoryPage(driver);
    }


    public boolean isOnCheckoutStepTwo() {
        return waitForUrlContains("checkout-step-two");
    }


    public int getOrderedItemCount() {
        return orderItems.size();
    }

    public String getSubtotal() {
        return subtotalLabel.getText();
    }

    public String getTax() {
        return taxLabel.getText();
    }


    public double getTotalAsDouble() {
        String raw = totalLabel.getText();
        return Double.parseDouble(raw.replaceAll("[^\\d.]", ""));
    }

    public boolean isSummaryDisplayed() {
        return summaryInfo.isDisplayed();
    }
}
