package selenium_day_wise.day07;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSimpleAndAttribute {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://automationexercise.com/");

        Thread.sleep(2000);

        // 1. Basic XPath
        WebElement login = driver.findElement(
                By.xpath("//a[@href='/login']")
        );

        login.click();

        Thread.sleep(2000);

        // 2. Using attribute XPath
        WebElement email = driver.findElement(
                By.xpath("//input[@data-qa='login-email']")
        );

        email.sendKeys("test@gmail.com");

        // 3. Using multiple attributes
        WebElement password = driver.findElement(
                By.xpath("//input[@data-qa='login-password'][@type='password']")
        );

        password.sendKeys("Test123");

        // 4. Using AND operator
        WebElement loginButton = driver.findElement(
                By.xpath("//button[@data-qa='login-button' and @type='submit']")
        );

        loginButton.click();

        Thread.sleep(2000);

        // 5. Using contains()
        WebElement signup = driver.findElement(
                By.xpath("//a[contains(@href,'/login')]")
        );

        System.out.println("Contains XPath: " + signup.getText());

        // 6. Using starts-with()
        WebElement emailField = driver.findElement(
                By.xpath("//input[starts-with(@data-qa,'login-email')]")
        );

        System.out.println("Email field displayed: " +
                emailField.isDisplayed());

        // 7. Using text()
        WebElement home = driver.findElement(
                By.xpath("//a[text()=' Home']")
        );

        System.out.println("Home: " + home.getText());

        // 8. Using OR operator
        WebElement userEmail = driver.findElement(
                By.xpath("//input[@type='email' or @name='email']")
        );

        System.out.println("Email field found: " +
                userEmail.isDisplayed());

        // 9. Using normalize-space()
        WebElement homeElement = driver.findElement(
                By.xpath("//a[normalize-space()='Home']")
        );

        System.out.println(homeElement.getText());

        driver.quit();
    }
}
