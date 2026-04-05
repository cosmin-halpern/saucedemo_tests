package com.interviu.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.stream.Collectors;

public class InventoryPage extends BasePage {

    private static final By SORT_CONTAINER = By.cssSelector("[data-test='product-sort-container']");

    //--- Constructor
    public InventoryPage(WebDriver driver) {
        super(driver);
        waitForVisibleElement(SORT_CONTAINER);
    }


    // --- Locators
    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "inventory_item")
    private List<WebElement> inventoryItems;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> itemNames;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement burgerMenu;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    @FindBy(css = "[data-test='product-sort-container']")
    private WebElement sortDropdown;

    private static final By ADD_TO_CART_BUTTONS =
            By.cssSelector("[data-test^='add-to-cart']");

    private static final By REMOVE_BUTTONS =
            By.cssSelector("[data-test^='remove']");



    //--- Actions

    /**
     * Adds the first product
     */
    public InventoryPage addFirstItemToCart() {
        List<WebElement> buttons = driver.findElements(ADD_TO_CART_BUTTONS);
        if (buttons.isEmpty()) throw new IllegalStateException("No 'Add to cart' buttons found");
        safeClick(buttons.get(0));
        return this;
    }

    /**
     * Adds item at the given 0-based index.
     */
    public void addItemToCartByIndex(int index) {
        List<WebElement> buttons = driver.findElements(ADD_TO_CART_BUTTONS);
        if (index >= buttons.size())
            throw new IllegalArgumentException("Index " + index + " out of bounds (size=" + buttons.size() + ")");
        safeClick(buttons.get(index));
    }

    public void removeFirstItemFromCart() {
        List<WebElement> buttons = driver.findElements(REMOVE_BUTTONS);
        if (buttons.isEmpty()) throw new IllegalStateException("No 'Remove' buttons found");
        safeClick(buttons.get(0));
    }

    public CartPage goToCart() {
        safeClick(cartIcon);
        return new CartPage(driver);
    }

    public InventoryPage sortBy(String visibleText) {
        new Select(waitForClickable(SORT_CONTAINER)).selectByVisibleText(visibleText);
        return this;
    }

    public LoginPage logout() {
        safeClick(burgerMenu);
        waitForClickable(logoutLink).click();
        return new LoginPage(driver);
    }


    public boolean isOnInventoryPage() {
        return waitForUrlContains("inventory");
    }

    public String getPageTitle() {
        return pageTitle.getText();
    }

    public int getInventoryItemCount() {
        return inventoryItems.size();
    }

    public int getCartBadgeCount() {
        try {
            return Integer.parseInt(cartBadge.getText());
        } catch (Exception e) {
            return 0;
        }
    }

    public boolean isCartBadgeVisible() {
        try {
            return cartBadge.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public List<String> getProductNames() {
        return itemNames.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public List<Double> getProductPrices() {
        return driver.findElements(By.className("inventory_item_price"))
                .stream()
                .map(el -> Double.parseDouble(el.getText().replace("$", "")))
                .collect(Collectors.toList());
    }
}
