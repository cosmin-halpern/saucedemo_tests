package com.interviu.tests;

import com.interviu.config.TestConstants;
import com.interviu.pages.InventoryPage;
import com.interviu.pages.LoginPage;
import com.interviu.utils.BaseTest;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class InventoryTests extends BaseTest {

    private InventoryPage loginAsStandardUser() {
        return new LoginPage(getDriver())
                .loginAs(TestConstants.STANDARD_USER, TestConstants.VALID_PASSWORD);
    }

    @Test(description = "Inventory page loads with exactly 6 products")
    public void inventoryShowsSixProducts() {
        assertEquals(loginAsStandardUser().getInventoryItemCount(), 6);
    }

    @Test(description = "Products sorted A-Z are in ascending alphabetical order")
    public void sortByNameAscending() {
        InventoryPage page = loginAsStandardUser().sortBy("Name (A to Z)");
        List<String> names = page.getProductNames();

        for (int i = 0; i < names.size() - 1; i++) {
            assertTrue(names.get(i).compareToIgnoreCase(names.get(i + 1)) <= 0,
                    "Products not in A→Z order: '" + names.get(i) + "' before '" + names.get(i + 1) + "'");
        }
    }

    @Test(description = "Products sorted Z-A are in descending alphabetical order")
    public void sortByNameDescending() {
        InventoryPage page = loginAsStandardUser().sortBy("Name (Z to A)");
        List<String> names = page.getProductNames();

        for (int i = 0; i < names.size() - 1; i++) {
            assertTrue(names.get(i).compareToIgnoreCase(names.get(i + 1)) >= 0,
                    "Products not in Z→A order: '" + names.get(i) + "' before '" + names.get(i + 1) + "'");
        }
    }

    @Test(description = "Products sorted by price low-to-high are in ascending price order")
    public void sortByPriceLowToHigh() {
        InventoryPage page = loginAsStandardUser().sortBy("Price (low to high)");
        List<Double> prices = page.getProductPrices();

        for (int i = 0; i < prices.size() - 1; i++) {
            assertTrue(prices.get(i) <= prices.get(i + 1),
                    "Prices not in ascending order: " + prices.get(i) + " before " + prices.get(i + 1));
        }
    }

    @Test(description = "Products sorted by price high-to-low are in descending price order")
    public void sortByPriceHighToLow() {
        InventoryPage page = loginAsStandardUser().sortBy("Price (high to low)");
        List<Double> prices = page.getProductPrices();

        for (int i = 0; i < prices.size() - 1; i++) {
            assertTrue(prices.get(i) >= prices.get(i + 1),
                    "Prices not in descending order: " + prices.get(i) + " before " + prices.get(i + 1));
        }
    }
}
