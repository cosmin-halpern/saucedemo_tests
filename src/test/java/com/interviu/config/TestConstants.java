package com.interviu.config;

public final class TestConstants {

    private TestConstants() {}

    //--- URL's
    public static final String BASE_URL           = "https://www.saucedemo.com";
    public static final String INVENTORY_URL      = BASE_URL + "/inventory.html";

    //-- Credentioals
    public static final String STANDARD_USER  = "standard_user";
    public static final String LOCKED_USER    = "locked_out_user";
    public static final String VALID_PASSWORD = "secret_sauce";

    public static final String INVALID_USER     = "invalid_user";
    public static final String INVALID_PASSWORD = "wrong_password";

    // --- Expected Messages
    public static final String ERR_LOCKED_USER      =
            "Epic sadface: Sorry, this user has been locked out.";
    public static final String ERR_INVALID_CREDS    =
            "Epic sadface: Username and password do not match any user in this service";
    public static final String ERR_MISSING_USERNAME =
            "Epic sadface: Username is required";
    public static final String ERR_MISSING_PASSWORD =
            "Epic sadface: Password is required";
    public static final String ORDER_CONFIRMATION   =
            "Thank you for your order!";

    //--- Checkout Data
    public static final String CHECKOUT_FIRST_NAME = "John";
    public static final String CHECKOUT_LAST_NAME  = "Doe";
    public static final String CHECKOUT_ZIP_CODE   = "12345";

    //--- Timeouts
    public static final int EXPLICIT_WAIT_SECONDS = 10;
    public static final int PAGE_LOAD_TIMEOUT      = 30;
}

