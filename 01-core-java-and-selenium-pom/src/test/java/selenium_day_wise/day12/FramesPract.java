package selenium_day_wise.day12;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FramesPract {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/nested_frames");
        driver.switchTo().frame("frame-top");
        Thread.sleep(5000);
        driver.switchTo().frame("frame-left");
        String text = driver.findElement(By.tagName("body")).getText();
        System.out.println("Left Frame Text: " + text);
        Thread.sleep(5000);
        driver.switchTo().parentFrame();
        Thread.sleep(5000);
        driver.switchTo().frame("frame-middle");
        String middleText = driver.findElement(By.id("content")).getText();
        System.out.println("Middle Frame: " + middleText);
        Thread.sleep(5000);
        driver.switchTo().defaultContent();
        driver.quit();
    }
}
