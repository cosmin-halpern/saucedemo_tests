package com.interviu.pages;

import com.interviu.config.TestConstants;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TestConstants.EXPLICIT_WAIT_SECONDS));
        PageFactory.initElements(driver, this);
    }

    //---- Waits ----

    protected WebElement waitForVisibleElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForClickable(WebElement element) {
        return  wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    protected WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected boolean waitForUrlContains(String text) {
        return wait.until(ExpectedConditions.urlContains(text));
    }

    protected String waitForText(By locator) {
        WebElement element = waitForVisibleElement(locator);
        return element.getText();
    }

    //---- Actions -----

    protected void safeClick(WebElement element) {
        scrollIntoView(element);
        waitForClickable(element).click();
    }

    protected void safeType(WebElement element, String text) {
        scrollIntoView(element);
        element.clear();
        element.sendKeys(text);
    }

    private void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

}
