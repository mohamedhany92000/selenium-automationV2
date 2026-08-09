package com.Summary.Login;
import com.Summary.Pages.LoginPage;

import com.Summary.Utils.CustomSoftAssertion;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {

    private WebDriver driver;
    // tests
    @Test
    public void successfulLogin(){
        new LoginPage(driver)
                .enterUsername("standard_user")
                .enterPassword("secret_sauce")
                .clickLoginButton()
                .assertSuccessfulLoginSoft();

    }




    // configurations
    @BeforeMethod
    public void sutUp(){

        EdgeOptions options =new EdgeOptions();
        options.addArguments("start-maximized");
        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        driver = new EdgeDriver(options);

        new LoginPage(driver).navigateToLoginPage();
    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
        CustomSoftAssertion.customAssertAll();


    }







}
