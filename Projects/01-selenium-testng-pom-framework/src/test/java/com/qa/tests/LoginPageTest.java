package com.qa.tests;

import com.qa.dataProviders.LoginDataProvider;
import com.qa.pages.LoginPage;
import com.qa.utils.CsvUtils;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class LoginPageTest extends BaseTest{


    @Test(priority = 1)
    public void logInButton(){
        LoginPage loginPage = new LoginPage(driver);
//        Assert.assertTrue(loginPage.clickable(loginPage.loginButton));
        Assert.assertTrue(false);
    }

    @Test(dependsOnMethods = "logInButton",
            dataProvider = "loginData",dataProviderClass = LoginDataProvider.class)

    public void logIn(String username , String password,String result){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username,password);


        if(result.equals("SUCCESS")){
            Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
        }else{
           String actualError = loginPage.getError();
            Assert.assertEquals(actualError, result);
        }

    }

//
//    @DataProvider(name = "loginData")
//    public Object[][] logindetails(){
//        return new Object[][]{
//                {"standard_user","secret_sauce"},
//                {"Invalid_use" , "secret_sauce"},
//                {"standard_user","Invalid_pass"},
//                {"Invalid_use" , "Invalid_pass"}
//
//        };
//    }

    //moved to dataProviders
//    @DataProvider(name = "loginData")
//    public Object[][] logindetails(){
//
//        String path = System.getProperty("user.dir")+"\\src\\test\\resources\\loginData.csv";
//        return CsvUtils.readCSVData(path);
//    }

}
