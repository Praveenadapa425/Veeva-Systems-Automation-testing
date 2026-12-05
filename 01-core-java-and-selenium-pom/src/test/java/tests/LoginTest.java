package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;

public class LoginTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");


        LoginPage page = new LoginPage(driver);

        page.display();

        page.enterUsername("standard_user");
        page.enterPassword("secret_sauce");
        page.clickLogin();

        driver.quit();
    }
}