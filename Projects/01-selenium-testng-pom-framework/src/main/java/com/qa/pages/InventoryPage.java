package com.qa.pages;

import com.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.Locale;

public class InventoryPage extends BasePage {

    public InventoryPage(WebDriver driver){
         super(driver);
    }
    private final By cart = By.cssSelector(".shopping_cart_link");
    private final By menu = By.id("react-burger-menu-btn");
    private final By allItems = By.id("inventory_sidebar_link");
    private final By logout = By.id("logout_sidebar_link");
    private final By resetAppStore = By.id("reset_sidebar_link");



    public void addCart(String itemName){
        By buttonLocator = By.id("add-to-cart-"+itemName.toLowerCase().replace(" ","-"));
        click(buttonLocator);
    }

    public void clickMenu(){
        click(menu);
    }

    public void  setLogout(){
        clickMenu();
        click(logout);
    }

    public CartPage clickCart(){
        click(cart);

        return new CartPage(driver);
    }



}
