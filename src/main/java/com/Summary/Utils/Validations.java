package com.Summary.Utils;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class Validations {

    private Validations(){}


    public static void validateTrue(boolean condition , String message){
        Assert.assertTrue(condition,message);
    }

        public static void validateFalse(boolean condition , String message){
        Assert.assertFalse(condition,message);
     }
    public static void validateEquals(String actual, String expected,String message){
        Assert.assertEquals(actual,expected,message);
    }

    public static void validateUnEquals(String actual, String expected,String message){
        Assert.assertNotEquals(actual,expected,message);
    }

    public static void validateUrl(WebDriver driver, String expected){
        Assert.assertEquals(BrowserActions.getCurrentUrl(driver),expected);
    }

    public static void validateTitle(WebDriver driver, String expected){
        Assert.assertEquals(ElementActions.getTitle(driver),expected);
    }



}
