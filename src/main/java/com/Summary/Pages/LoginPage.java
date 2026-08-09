package com.Summary.Pages;

import com.Summary.Utils.BrowserActions;
import com.Summary.Utils.CustomSoftAssertion;
import com.Summary.Utils.ElementActions;
import com.Summary.Utils.Validations;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class LoginPage {

    // Locators
    private final WebDriver driver;
    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public LoginPage navigateToLoginPage() {
        BrowserActions.navigateToUrl(driver, "https://www.saucedemo.com/");
        return this;
    }

    public LoginPage enterUsername(String username) {
        ElementActions.sendData(driver, usernameField, username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        ElementActions.sendData(driver, passwordField, password);
        return this;
    }

    public LoginPage clickLoginButton() {
        ElementActions.clickElement(driver, loginButton);
        return this;
    }

    public String getErrorMessage() {
        return ElementActions.getText(driver, errorMessage);
    }



    public LoginPage assertSuccessfulLoginUrl() {
        CustomSoftAssertion.softAssert.assertEquals(BrowserActions.getCurrentUrl(driver),"https://www.saucedemo.com/inventory.html","error url expected");
        return this;
    }

    public LoginPage assertSuccessfulLoginTitle() {
        CustomSoftAssertion.softAssert.assertEquals(ElementActions.getTitle(driver),"Swag Labs","error title");
        return this;
    }

    public LoginPage assertSuccessfulLoginSoft(){
        assertSuccessfulLoginUrl().assertSuccessfulLoginTitle();
        return this;
    }



    public LoginPage assertSuccessfulLogin() {
        Assert.assertEquals(
                BrowserActions.getCurrentUrl(driver),
                "https://www.saucedemo.com/inventory.html"
        );
        return this;
    }

    public LoginPage assertUnsuccessfulLogin() {
        Assert.assertEquals(
                getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service"
        );
        return this;
    }
}