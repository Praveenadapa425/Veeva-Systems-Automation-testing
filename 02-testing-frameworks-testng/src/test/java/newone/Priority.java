package newone;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class Priority {
    WebDriver driver;   // class-level variable, shared by all methods


    @Test (priority = -1)
    public void raju() throws InterruptedException {
        System.out.println("raju");
    }


    @Ignore
    @Test(priority = 0)
    public void srinu() throws InterruptedException {
        System.out.println("srinu");

    }

    @Test (priority = 2)
    public void praveen() throws InterruptedException {
        System.out.println("Praveen");
    }


    @Test(priority = 2)
    public void adapa() throws InterruptedException {
        System.out.println("adapa");

    }

}
