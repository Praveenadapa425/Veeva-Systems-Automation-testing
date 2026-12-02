package selenium_day_wise.day01;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class test {


    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com");

        System.out.println(driver.getTitle());


        driver.get("https://youtube.com");
        System.out.println("Title name: "+driver.getTitle());

        driver.get("https://maya.adityauniversity.in/");

        System.out.println("Page Title: " + driver.getTitle());

        driver.quit();
    }

}
