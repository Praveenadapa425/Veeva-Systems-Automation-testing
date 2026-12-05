package selenium_topic_wise.screenshot;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

    public class ScreenShotDemo {

        public static void main(String[] args) throws IOException {

            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.get("https://www.x.com");

            // Capture screenshot
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);

            // Save screenshot
            File destination = new File("screenshots/google1.png");
            destination.getParentFile().mkdirs();

            Files.copy(source.toPath(), destination.toPath());

            System.out.println("Screenshot captured successfully!");

            //System.out.println(source.toPath()+" "+destination.toPath());
            driver.close();
        }
    }
