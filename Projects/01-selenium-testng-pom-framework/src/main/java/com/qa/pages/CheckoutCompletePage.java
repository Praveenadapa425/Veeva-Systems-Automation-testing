package com.qa.pages;

import com.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage extends BasePage {
    CheckoutCompletePage(WebDriver driver){
        super(driver);
    }

    private final By backHomeButton = By.id("back-to-products");
    private final By successMsg = By.className("complete-header");

    public InventoryPage clickBackHome(){
        click(backHomeButton);
        return new InventoryPage(driver);
    }

    public String getSuccessMsg(){
        return getText(successMsg);
    }
}
