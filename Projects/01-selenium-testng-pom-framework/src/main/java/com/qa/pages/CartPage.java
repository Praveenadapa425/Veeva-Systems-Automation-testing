package com.qa.pages;

import com.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage extends BasePage {

    private final By cartItems = By.className("cart_item");
    private final By itemNames = By.className("inventory_item_name");
    private final By continueShoppingButton = By.id("continue-shopping");
    private final By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver){
        super(driver);
    }

    public int getCartItemCount(){
        return driver.findElements(cartItems).size();
    }

    public boolean isItemInCart(String itemName) {
        List<WebElement> names = driver.findElements(itemNames);
        return names.stream().anyMatch(e -> e.getText().trim().equals(itemName));
    }

    private By removeButtonFor(String itemName){
        return By.id("remove-" + itemName.toLowerCase().replace(" ", "-"));
    }

    public void removeItem(String itemName) {
        click(removeButtonFor(itemName));
    }

    public InventoryPage clickContinueShopping(){
        click(continueShoppingButton);
        return new InventoryPage(driver);
    }

    public CheckoutStepOnePage clickCheckout(){
        click(checkoutButton);
        return new CheckoutStepOnePage(driver);
    }




}
