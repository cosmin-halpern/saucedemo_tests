package com.interviu.tests;

import com.interviu.config.TestConstants;
import com.interviu.pages.InventoryPage;
import com.interviu.pages.LoginPage;
import com.interviu.utils.BaseTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class LoginTests extends BaseTest {

    @Test(description = "Standard user can log in and land on inventory page")
    public void standardUserCanLogin() {
        LoginPage loginPage = new LoginPage(getDriver());
        InventoryPage inventoryPage = loginPage.loginAs(
                TestConstants.STANDARD_USER,
                TestConstants.VALID_PASSWORD
        );

        assertTrue(inventoryPage.isOnInventoryPage(),
                "Expected to be on inventory page after login");
        assertEquals(inventoryPage.getPageTitle(), "Products",
                "Page title should be 'Products'");
    }

    @Test(description = "Inventory page shows all 6 products after successful login")
    public void loginShowsAllProducts() {
        LoginPage loginPage = new LoginPage(getDriver());
        InventoryPage inventoryPage = loginPage.loginAs(
                TestConstants.STANDARD_USER,
                TestConstants.VALID_PASSWORD
        );

        assertEquals(inventoryPage.getInventoryItemCount(), 6,
                "Inventory should show exactly 6 products");
    }


    @Test(description = "Locked-out user sees appropriate error message")
    public void lockedOutUserCannotLogin() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.loginExpectingFailure(
                TestConstants.LOCKED_USER,
                TestConstants.VALID_PASSWORD
        );

        assertTrue(loginPage.isErrorDisplayed(), "Error message should be visible");
        assertEquals(loginPage.getErrorMessage(), TestConstants.ERR_LOCKED_USER);
        assertTrue(loginPage.isOnLoginPage(), "User should remain on login page");
    }

    @Test(description = "Invalid username shows credentials mismatch error")
    public void invalidUsernameShowsError() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.loginExpectingFailure(
                TestConstants.INVALID_USER,
                TestConstants.VALID_PASSWORD
        );

        assertTrue(loginPage.isErrorDisplayed());
        assertEquals(loginPage.getErrorMessage(), TestConstants.ERR_INVALID_CREDS);
    }

    @Test(description = "Invalid password shows credentials mismatch error")
    public void invalidPasswordShowsError() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.loginExpectingFailure(
                TestConstants.STANDARD_USER,
                TestConstants.INVALID_PASSWORD
        );

        assertTrue(loginPage.isErrorDisplayed());
        assertEquals(loginPage.getErrorMessage(), TestConstants.ERR_INVALID_CREDS);
    }

    @Test(description = "Both fields invalid shows credentials mismatch error")
    public void bothFieldsInvalidShowsError() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.loginExpectingFailure(
                TestConstants.INVALID_USER,
                TestConstants.INVALID_PASSWORD
        );

        assertTrue(loginPage.isErrorDisplayed());
        assertEquals(loginPage.getErrorMessage(), TestConstants.ERR_INVALID_CREDS);
    }


    @Test(description = "Submitting with empty username shows 'Username is required' error")
    public void emptyUsernameShowsError() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.loginExpectingFailure("", TestConstants.VALID_PASSWORD);

        assertTrue(loginPage.isErrorDisplayed());
        assertEquals(loginPage.getErrorMessage(), TestConstants.ERR_MISSING_USERNAME);
    }

    @Test(description = "Submitting with empty password shows 'Password is required' error")
    public void emptyPasswordShowsError() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.loginExpectingFailure(TestConstants.STANDARD_USER, "");

        assertTrue(loginPage.isErrorDisplayed());
        assertEquals(loginPage.getErrorMessage(), TestConstants.ERR_MISSING_PASSWORD);
    }

    @Test(description = "Submitting both fields empty shows 'Username is required'")
    public void bothFieldsEmptyShowsUsernameError() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.loginExpectingFailure("", "");

        assertTrue(loginPage.isErrorDisplayed());
        assertEquals(loginPage.getErrorMessage(), TestConstants.ERR_MISSING_USERNAME);
    }

    @Test(description = "Whitespace-only username is treated as invalid credential")
    public void whitespaceUsernameIsRejected() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.loginExpectingFailure("   ", TestConstants.VALID_PASSWORD);

        assertTrue(loginPage.isErrorDisplayed(),
                "Login with whitespace-only username should show an error");
    }


    @Test(description = "Username field is case-sensitive - uppercase variant is rejected")
    public void usernameIsCaseSensitive() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.loginExpectingFailure(
                TestConstants.STANDARD_USER.toUpperCase(),
                TestConstants.VALID_PASSWORD
        );

        assertTrue(loginPage.isErrorDisplayed(),
                "Login should fail for uppercase username variant");
    }

    @Test(description = "User can log out and is redirected back to login page")
    public void userCanLogoutSuccessfully() {
        LoginPage loginPage = new LoginPage(getDriver());
        InventoryPage inventoryPage = loginPage.loginAs(
                TestConstants.STANDARD_USER,
                TestConstants.VALID_PASSWORD
        );

        LoginPage afterLogout = inventoryPage.logout();

        assertTrue(afterLogout.isOnLoginPage(),
                "After logout, user should be redirected to login page");
    }
}
