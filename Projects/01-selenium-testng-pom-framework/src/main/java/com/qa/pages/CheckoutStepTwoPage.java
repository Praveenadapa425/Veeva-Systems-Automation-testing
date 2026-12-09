package com.qa.pages;

import com.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutStepTwoPage extends BasePage {

    private final By pageTitle = By.className("title");
    private final By subtotalLabel = By.className("summary_subtotal_label");
    private final By taxLabel = By.className("summary_tax_label");
    private final By totalLabel = By.className("summary_total_label");
    private final By finishButton = By.xpath("//button[.='Finish']");
    private final By cancelButton = By.xpath("//button[text()='Cancel']");


    public CheckoutStepTwoPage(WebDriver driver) {
        super(driver);
    }

    public String getItemTotalText(){
        return getText(subtotalLabel).trim();
    }

    public String getTotalText(){
        return getText(totalLabel).trim();
    }

    public String getTaxText(){
        return getText(taxLabel).trim();
    }

    public CheckoutCompletePage clickFinish(){
        click(finishButton);
        return new CheckoutCompletePage(driver);
    }

    public InventoryPage clickCancel(){
        click(cancelButton);
        return new InventoryPage(driver);
    }



}
