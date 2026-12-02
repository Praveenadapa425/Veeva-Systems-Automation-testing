package selenium_topic_wise.mouse_actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.security.Key;

public class HoverDemo {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/hovers");

        //Action class for the mouse hover
        Actions action = new Actions(driver);


        // locating webElement
        WebElement image1 = driver.findElement(By.cssSelector("img[src='/img/avatar-blank.jpg']"));

        //performing move action to particular webelement
        action.moveToElement(image1).perform();

        Thread.sleep(3000);
        driver.close();




    }
}
