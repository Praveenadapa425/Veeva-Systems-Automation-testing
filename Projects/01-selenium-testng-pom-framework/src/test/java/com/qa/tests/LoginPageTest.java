package com.qa.tests;

import com.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class LoginPageTest extends BaseTest{

    @Test(dataProvider = "loginData")
    public void logIn(String username , String password){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username,password);
        String ExpectedUrl = "https://www.saucedemo.com/inventory.html";
        String currentUrl = driver.getCurrentUrl();
        System.out.println(currentUrl);
        Assert.assertEquals(ExpectedUrl ,currentUrl);
    }


    @DataProvider(name = "loginData")
    public Object[][] logindetails(){
        return new Object[][]{
                {"standard_user","secret_sauce"},
                {"Invalid_use" , "secret_sauce"},
                {"standard_user","Invalid_pass"},
                {"Invalid_use" , "Invalid_pass"}

        };
    }

}
