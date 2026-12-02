package selenium_day_wise.day11;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitsPractice {
    public void implict(){

        // Implict Type


        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/dynamic_loading");
        driver.findElement(By.linkText("Example 1: Element on page that is hidden")).click();
        driver.findElement(By.xpath("//button[text()='Start']")).click();
        driver.quit();

    }
    public void explict(){

        // Explict Type
        WebDriver driver=new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/dynamic_loading");
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.findElement(By.linkText("Example 2: Element rendered after the fact")).click();
        driver.findElement(By.xpath("//button[text()='Start']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish")));
    }
    public static void main(String[] args){
        WaitsPractice wp=new WaitsPractice();
        wp.implict();
        wp.explict();

    }
}
