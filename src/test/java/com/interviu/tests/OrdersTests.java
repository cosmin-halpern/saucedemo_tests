package com.interviu.tests;

import com.interviu.config.TestConstants;
import com.interviu.pages.*;
import com.interviu.utils.BaseTest;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.*;

public class OrdersTests  extends BaseTest {

//Login Handler
    private InventoryPage loginAsStandardUser() {
        return new LoginPage(getDriver())
                .loginAs(TestConstants.STANDARD_USER, TestConstants.VALID_PASSWORD);
    }



    @Test(description = "User can complete a full order with a single item")
    public void canCompleteOrderWithSingleItem() {
        CheckoutCompletePage confirmationPage = loginAsStandardUser()
                .addFirstItemToCart()
                .goToCart()
                .proceedToCheckout()
                .fillInformation(
                        TestConstants.CHECKOUT_FIRST_NAME,
                        TestConstants.CHECKOUT_LAST_NAME,
                        TestConstants.CHECKOUT_ZIP_CODE
                )
                .clickContinue()
                .clickFinish();

        assertTrue(confirmationPage.isOnConfirmationPage(),
                "Expected to land on checkout-complete page");
        assertEquals(confirmationPage.getConfirmationHeader(),
                TestConstants.ORDER_CONFIRMATION,
                "Confirmation header should match expected text");
    }

    @Test(description = "User can complete a full order with multiple items")
    public void canCompleteOrderWithMultipleItems() {
        InventoryPage inventoryPage = loginAsStandardUser();
        inventoryPage.addItemToCartByIndex(0);
        inventoryPage.addItemToCartByIndex(1);
        inventoryPage.addItemToCartByIndex(2);

        assertEquals(inventoryPage.getCartBadgeCount(), 3,
                "Cart badge should show 3 items");

        CartPage cartPage = inventoryPage.goToCart();
        assertEquals(cartPage.getCartItemCount(), 3,
                "Cart page should list 3 items");

        CheckoutCompletePage confirmationPage = cartPage
                .proceedToCheckout()
                .fillInformation(
                        TestConstants.CHECKOUT_FIRST_NAME,
                        TestConstants.CHECKOUT_LAST_NAME,
                        TestConstants.CHECKOUT_ZIP_CODE
                )
                .clickContinue()
                .clickFinish();

        assertTrue(confirmationPage.isOnConfirmationPage());
        assertEquals(confirmationPage.getConfirmationHeader(), TestConstants.ORDER_CONFIRMATION);
    }

    @Test(description = "Cart badge count increments correctly as items are added")
    public void cartBadgeIncrementsCorrectly() {
        InventoryPage inventoryPage = loginAsStandardUser();

        assertFalse(inventoryPage.isCartBadgeVisible(),
                "Badge should not be visible when cart is empty");

        inventoryPage.addItemToCartByIndex(0);
        assertEquals(inventoryPage.getCartBadgeCount(), 1);

        inventoryPage.addItemToCartByIndex(1);
        assertEquals(inventoryPage.getCartBadgeCount(), 2);
    }

    @Test(description = "Items added to cart are correctly reflected on the cart page")
    public void cartPageReflectsAddedItems() {
        InventoryPage inventoryPage = loginAsStandardUser();
        List<String> allProducts   = inventoryPage.getProductNames();
        String firstProduct        = allProducts.get(0);

        inventoryPage.addItemToCartByIndex(0);
        CartPage cartPage = inventoryPage.goToCart();

        assertTrue(cartPage.containsItem(firstProduct),
                "Cart should contain the item that was added: " + firstProduct);
    }

    @Test(description = "Order summary on step 2 lists all items from cart")
    public void orderSummaryListsAllCartItems() {
        InventoryPage inventoryPage = loginAsStandardUser();
        inventoryPage.addItemToCartByIndex(0);
        inventoryPage.addItemToCartByIndex(1);

        CheckoutStepTwoPage summaryPage = inventoryPage
                .goToCart()
                .proceedToCheckout()
                .fillInformation(
                        TestConstants.CHECKOUT_FIRST_NAME,
                        TestConstants.CHECKOUT_LAST_NAME,
                        TestConstants.CHECKOUT_ZIP_CODE
                )
                .clickContinue();

        assertTrue(summaryPage.isOnCheckoutStepTwo());
        assertEquals(summaryPage.getOrderedItemCount(), 2,
                "Summary should list 2 ordered items");
        assertTrue(summaryPage.isSummaryDisplayed());
    }

    @Test(description = "Order summary shows non-zero subtotal, tax, and total")
    public void orderSummaryShowsCorrectPriceSections() {
        CheckoutStepTwoPage summaryPage = loginAsStandardUser()
                .addFirstItemToCart()
                .goToCart()
                .proceedToCheckout()
                .fillInformation(
                        TestConstants.CHECKOUT_FIRST_NAME,
                        TestConstants.CHECKOUT_LAST_NAME,
                        TestConstants.CHECKOUT_ZIP_CODE
                )
                .clickContinue();

        assertTrue(summaryPage.getSubtotal().contains("Item total"),
                "Subtotal label should be present");
        assertTrue(summaryPage.getTax().contains("Tax"),
                "Tax label should be present");
        assertTrue(summaryPage.getTotalAsDouble() > 0,
                "Total should be greater than zero");
    }

    @Test(description = "Confirmation page displays image and back-to-products button")
    public void confirmationPageDisplaysExpectedElements() {
        CheckoutCompletePage confirmationPage = loginAsStandardUser()
                .addFirstItemToCart()
                .goToCart()
                .proceedToCheckout()
                .fillInformation(
                        TestConstants.CHECKOUT_FIRST_NAME,
                        TestConstants.CHECKOUT_LAST_NAME,
                        TestConstants.CHECKOUT_ZIP_CODE
                )
                .clickContinue()
                .clickFinish();

        assertTrue(confirmationPage.isConfirmationImageDisplayed(),
                "Pony express image should be displayed on confirmation");
        assertFalse(confirmationPage.getConfirmationText().isEmpty(),
                "Confirmation body text should not be empty");
    }

    @Test(description = "Back to Products from confirmation reloads inventory")
    public void backToProductsFromConfirmationLoadsInventory() {
        CheckoutCompletePage confirmationPage = loginAsStandardUser()
                .addFirstItemToCart()
                .goToCart()
                .proceedToCheckout()
                .fillInformation(
                        TestConstants.CHECKOUT_FIRST_NAME,
                        TestConstants.CHECKOUT_LAST_NAME,
                        TestConstants.CHECKOUT_ZIP_CODE
                )
                .clickContinue()
                .clickFinish();

        InventoryPage inventoryPage = confirmationPage.backToProducts();

        assertTrue(inventoryPage.isOnInventoryPage(),
                "Clicking 'Back to Products' should navigate to inventory");
        assertEquals(inventoryPage.getInventoryItemCount(), 6);
    }


    @Test(description = "Submitting checkout form with empty first name shows error")
    public void emptyFirstNameBlocksCheckout() {
        CheckoutStepOnePage checkoutStep1 = loginAsStandardUser()
                .addFirstItemToCart()
                .goToCart()
                .proceedToCheckout()
                .fillInformation("", TestConstants.CHECKOUT_LAST_NAME, TestConstants.CHECKOUT_ZIP_CODE)
                .clickContinueExpectingError();

        assertTrue(checkoutStep1.isErrorDisplayed(),
                "An error should appear when First Name is empty");
        assertTrue(checkoutStep1.isOnCheckoutStepOne(),
                "User should stay on checkout step 1");
    }

    @Test(description = "Submitting checkout form with empty last name shows error")
    public void emptyLastNameBlocksCheckout() {
        CheckoutStepOnePage checkoutStep1 = loginAsStandardUser()
                .addFirstItemToCart()
                .goToCart()
                .proceedToCheckout()
                .fillInformation(TestConstants.CHECKOUT_FIRST_NAME, "", TestConstants.CHECKOUT_ZIP_CODE)
                .clickContinueExpectingError();

        assertTrue(checkoutStep1.isErrorDisplayed());
        assertTrue(checkoutStep1.isOnCheckoutStepOne());
    }

    @Test(description = "Submitting checkout form with empty postal code shows error")
    public void emptyPostalCodeBlocksCheckout() {
        CheckoutStepOnePage checkoutStep1 = loginAsStandardUser()
                .addFirstItemToCart()
                .goToCart()
                .proceedToCheckout()
                .fillInformation(TestConstants.CHECKOUT_FIRST_NAME, TestConstants.CHECKOUT_LAST_NAME, "")
                .clickContinueExpectingError();

        assertTrue(checkoutStep1.isErrorDisplayed());
        assertTrue(checkoutStep1.isOnCheckoutStepOne());
    }

    @Test(description = "Cancel on checkout step 1 returns user to cart with items intact")
    public void cancelOnCheckoutStep1ReturnsToCart() {
        CartPage cartPage = loginAsStandardUser()
                .addFirstItemToCart()
                .goToCart()
                .proceedToCheckout()
                .clickCancel();

        assertTrue(cartPage.isOnCartPage(),
                "Cancelling step 1 should return to cart page");
        assertEquals(cartPage.getCartItemCount(), 1,
                "Cart should still contain the added item after cancel");
    }

    @Test(description = "Cancel on checkout step 2 returns user to inventory page")
    public void cancelOnCheckoutStep2ReturnsToInventory() {
        InventoryPage inventoryPage = loginAsStandardUser()
                .addFirstItemToCart()
                .goToCart()
                .proceedToCheckout()
                .fillInformation(
                        TestConstants.CHECKOUT_FIRST_NAME,
                        TestConstants.CHECKOUT_LAST_NAME,
                        TestConstants.CHECKOUT_ZIP_CODE
                )
                .clickContinue()
                .clickCancel();

        assertTrue(inventoryPage.isOnInventoryPage(),
                "Cancelling step 2 should navigate back to inventory");
    }


    @Test(description = "Removing all items in cart leaves cart empty")
    public void removingAllItemsLeavesCartEmpty() {
        InventoryPage inventoryPage = loginAsStandardUser();
        inventoryPage.addItemToCartByIndex(0);

        CartPage cartPage = inventoryPage.goToCart();
        assertEquals(cartPage.getCartItemCount(), 1);

        cartPage.removeItemByIndex(0);
        assertTrue(cartPage.isCartEmpty(),
                "Cart should be empty after removing the only item");
    }

    @Test(description = "Item added and then removed from inventory page does not appear in cart")
    public void itemRemovedFromInventoryNotInCart() {
        InventoryPage inventoryPage = loginAsStandardUser();
        inventoryPage.addFirstItemToCart();

        assertEquals(inventoryPage.getCartBadgeCount(), 1);

        inventoryPage.removeFirstItemFromCart();

        assertFalse(inventoryPage.isCartBadgeVisible(),
                "Cart badge should disappear after removing the item");

        CartPage cartPage = inventoryPage.goToCart();
        assertTrue(cartPage.isCartEmpty(),
                "Cart should be empty after item was removed before navigating");
    }

    @Test(description = "Continue Shopping from cart page returns to full inventory")
    public void continueShoppingFromCartReturnsToInventory() {
        InventoryPage inventoryPage = loginAsStandardUser()
                .addFirstItemToCart()
                .goToCart()
                .continueShopping();

        assertTrue(inventoryPage.isOnInventoryPage());
        assertEquals(inventoryPage.getInventoryItemCount(), 6);
    }

    @Test(description = "Adding all 6 items and completing checkout works end-to-end")
    public void canOrderAllSixItemsSuccessfully() {
        InventoryPage inventoryPage = loginAsStandardUser();
        for (int i = 0; i < 6; i++) {
            inventoryPage.addItemToCartByIndex(0);
        }

        assertEquals(inventoryPage.getCartBadgeCount(), 6,
                "All 6 items should be in cart");

        CheckoutCompletePage confirmationPage = inventoryPage
                .goToCart()
                .proceedToCheckout()
                .fillInformation(
                        TestConstants.CHECKOUT_FIRST_NAME,
                        TestConstants.CHECKOUT_LAST_NAME,
                        TestConstants.CHECKOUT_ZIP_CODE
                )
                .clickContinue()
                .clickFinish();

        assertTrue(confirmationPage.isOnConfirmationPage());
        assertEquals(confirmationPage.getConfirmationHeader(), TestConstants.ORDER_CONFIRMATION);
    }
}
