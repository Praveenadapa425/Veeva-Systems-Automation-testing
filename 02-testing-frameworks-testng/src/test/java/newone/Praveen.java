package newone;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Praveen{

    WebDriver driver;   // class-level variable, shared by all methods

    @BeforeClass
    public void setUp() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://maya.adityauniversity.in/");
        Thread.sleep(3000);
    }

    @Test
    public void raju() throws InterruptedException {
        driver.findElement(By.xpath("(//a[.='My Maya'])[2]")).isDisplayed();

        Thread.sleep(3000);
    }

    @Test(enabled=false)
    public void srinu() throws InterruptedException {
        driver.findElement(By.xpath("//a[.='Login']")).click();
        Thread.sleep(5000);
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

