package com.Summary.Utils;

import org.testng.asserts.SoftAssert;

public class CustomSoftAssertion extends SoftAssert {

    public static CustomSoftAssertion softAssert =new CustomSoftAssertion();
    public static void customAssertAll(){
        try {
            softAssert.assertAll("Custom Soft Assertion");
        } catch (Exception e){

            System.out.println("Custom Soft Assertion failed");
        }

    }


}
