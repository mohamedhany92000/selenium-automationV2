package com.Summary.Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ElementActions {

    private ElementActions() {
    }

    // Send Data
    public static void sendData(WebDriver driver, By locator, String data) {
        Waits.waitForElementVisible(driver, locator);
        Scrolling.scrollToElement(driver, locator);
        findElement(driver,locator).sendKeys(data);
    }

    // Click Element
    public static void clickElement(WebDriver driver, By locator) {
        Waits.waitForElementVisible(driver, locator);
        Scrolling.scrollToElement(driver, locator);
        findElement(driver,locator).click();
    }

    // Get Text
    public static String getText(WebDriver driver, By locator) {
        Waits.waitForElementVisible(driver, locator);
        Scrolling.scrollToElement(driver, locator);
        return findElement(driver,locator).getText();
    }

    public static WebElement findElement(WebDriver driver , By locator){

        return driver.findElement(locator);

    }
   //new
    public static String getTitle(WebDriver driver ){

        return driver.getTitle();

    }

    public static void refresh(WebDriver driver ){

         driver.navigate().refresh();

    }





}