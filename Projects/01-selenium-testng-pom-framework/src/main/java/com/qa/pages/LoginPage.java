package com.qa.pages;

import com.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {


    public LoginPage(WebDriver driver){
        super(driver);
    }

    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    public final By loginButton = By.id("login-button");
    private final By error = By.cssSelector("[data-test=\"error\"]");


    private void enterUsername(String name){
        sendText(usernameInput , name);
    }
    private void enterPassword(String password){
        sendText(passwordInput , password);
    }

    private void clickLogin(){
        click(loginButton);
    }

    public String getError(){
        return getText(error);
    }

    public InventoryPage login(String username , String password){
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return new InventoryPage(driver);
    }



}
