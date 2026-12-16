package com.qa.pages;

import com.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class InventoryPage extends BasePage {


    private final By cart = By.cssSelector(".shopping_cart_link");
    private final By menu = By.id("react-burger-menu-btn");
    private final By allItems = By.id("inventory_sidebar_link");
    private final By logout = By.id("logout_sidebar_link");
    private final By resetAppStore = By.id("reset_sidebar_link");
    private final By addToCartButtons = By.cssSelector("button[id^='add-to-cart']");
    private final By shoppingCartBadge = By.className("shopping_cart_badge");
    private final By inventoryItems = By.xpath( "//div[@class=\"inventory_item_name\"]");

    public InventoryPage(WebDriver driver){
        super(driver);
    }

    public void addToCart(String itemName){
        By buttonLocator = By.id("add-to-cart-"+itemName.toLowerCase().replace(" ","-"));
        click(buttonLocator);
    }

    public void addCartAllItems(){
        List<WebElement> buttons = driver.findElements(addToCartButtons);
        for(WebElement button :buttons){
            button.click();
        }
    }

    public void openMenu(){
        click(menu);
    }

    public void  setLogout(){
        openMenu();
        click(logout);
    }

    public int getItemsCount(){
        List<WebElement> inventoryList = driver.findElements(inventoryItems);
        return inventoryList.size();
    }

    public void removeItem(String itemName){
        By buttonLocator = By.id("remove-"+itemName.toLowerCase().replace(" ","-"));
        click(buttonLocator);
    }

    public String getCartSize(){
          return getText(shoppingCartBadge).trim();
    }

    public CartPage openCart(){
        click(cart);
        return new CartPage(driver);
    }



}
