package com.qa.pages;

import com.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {


    protected LoginPage(WebDriver driver){
        super(driver);
    }

    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");


    public void enterUsername(String name){
        sendText(usernameInput , name);
    }
    public void enterPassword(String password){
        sendText(passwordInput , password);
    }

    public void clickLogin(){
        click(loginButton);
    }

    public InventoryPage login(String username , String password){
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return new InventoryPage(driver);
    }



}
