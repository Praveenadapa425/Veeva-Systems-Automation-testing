package selenium_day_wise.day12;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertsPractice {
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver=new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        // Alert Box
        System.out.println(driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).getText());
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
        Thread.sleep(2000);
        Alert alert=driver.switchTo().alert();
        System.out.println(alert.getText());
        alert.accept();


        // Confirm Box
        System.out.println(driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).getText());
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
        Thread.sleep(2000);
        System.out.println(alert.getText());
        alert.accept();
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
        Thread.sleep(2000);
        alert.dismiss();


        // prompt.Box
        System.out.println(driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).getText());
        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
        System.out.println(alert.getText());
        Thread.sleep(2000);
        alert.sendKeys("Lalitha Devi");
        alert.accept();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
        alert.dismiss();

    }
}
