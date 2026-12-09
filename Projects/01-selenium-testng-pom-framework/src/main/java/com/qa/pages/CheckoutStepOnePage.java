package com.qa.pages;

import com.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutStepOnePage extends BasePage {

    private final By firstNameInput = By.id("first-name");
    private final By lastNameInput = By.id("last-name");
    private final By postalCodeInput = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By cancelButton = By.id("cancel");

    CheckoutStepOnePage(WebDriver driver){
        super(driver);
    }

    public void  enterFirstName(String firstName){
        sendText(firstNameInput , firstName);
    }

    public void enterLastName(String lastName){
        sendText(lastNameInput, lastName);
    }

    public void enterPostalCode(String postalCode){
        sendText(postalCodeInput ,postalCode);
    }

    public CheckoutStepTwoPage clickContinueButton(){
        click(continueButton);
        return new CheckoutStepTwoPage(driver);
    }

    public void fillCustomerDetails(String firstName , String lastName,String postalCode){
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
    }

    public CartPage clickCancel(){
        click(cancelButton);
        return new CartPage(driver);
    }



}
