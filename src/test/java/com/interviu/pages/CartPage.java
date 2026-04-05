package com.interviu.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.stream.Collectors;

public class CartPage extends BasePage {


    // -- Constructor

    public CartPage(WebDriver driver) {
        super(driver);
    }

    //--- Locators

    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> cartItemNames;

    @FindBy(css = "[data-test='checkout']")
    private WebElement checkoutButton;

    @FindBy(css = "[data-test='continue-shopping']")
    private WebElement continueShoppingButton;

    private static final By REMOVE_BUTTONS =
            By.cssSelector("[data-test^='remove']");

    // --- Actions

    public CheckoutStepOnePage proceedToCheckout() {
        safeClick(checkoutButton);
        return new CheckoutStepOnePage(driver);
    }

    public InventoryPage continueShopping() {
        safeClick(continueShoppingButton);
        return new InventoryPage(driver);
    }

    public void removeItemByIndex(int index) {
        List<WebElement> buttons = driver.findElements(REMOVE_BUTTONS);
        if (index >= buttons.size())
            throw new IllegalArgumentException("Remove button index out of bounds");
        safeClick(buttons.get(index));
    }


    public boolean isOnCartPage() {
        return waitForUrlContains("cart");
    }

    public int getCartItemCount() {
        return cartItems.size();
    }

    public boolean isCartEmpty() {
        return cartItems.isEmpty();
    }

    public List<String> getCartItemNames() {
        return cartItemNames.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public boolean containsItem(String productName) {
        return getCartItemNames().stream()
                .anyMatch(name -> name.equalsIgnoreCase(productName));
    }


}
