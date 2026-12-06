package selenium_topic_wise.utility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


import java.io.IOException;
import java.time.Duration;

public class DataDrivenTesting {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.testerrank.com/loan/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.findElement(By.id("email")).sendKeys("amit@loanbazaar.com");
        driver.findElement(By.id("password")).sendKeys("Loan@123");
        driver.findElement(By.id("loginBtn")).click();
        driver.findElement(By.id("quickEmi")).click();



        String filePath = System.getProperty("user.dir") + "\\src\\test\\java\\selenium_topic_wise\\utility\\DDTOne.xlsx";
        int row = ExcelUtil.getRowCount(filePath,"Sheet1");
        String sheet = "Sheet8";

        for(int i=1;i<=row;i++){

           // Reading data form Excel
            String loanType = ExcelUtil.getCellData(filePath,sheet,i,1);
            String loanAmount = ExcelUtil.getCellData(filePath,sheet , i,2);
            String interestRate = ExcelUtil.getCellData(filePath,sheet,i,3);
            String tenureYears = ExcelUtil.getCellData(filePath,sheet,i,4);
            String ExpectedTotAmount = ExcelUtil.getCellData(filePath,sheet,i,5);


            //Interacting with website
            WebElement loanTypeEle = driver.findElement(By.id("loanType"));
            Select loanTypeDD = new Select(loanTypeEle);
            //loanTypeDD.selectByValue(loanType);
            loanTypeDD.selectByIndex(0);

           WebElement la =  driver.findElement(By.id("emiLoanAmount"));
           la.clear();
           la.sendKeys(loanAmount);
           WebElement ir = driver.findElement(By.id("emiInterestRate"));
           ir.clear();
           ir.sendKeys(interestRate);
           WebElement ty = driver.findElement(By.id("emiTenure"));
           ty.clear();
           ty.sendKeys(tenureYears);

            String AutualTotAmount = driver.findElement(By.id("emiTotalPayment")).getText();

            System.out.println(AutualTotAmount +"   "+ExpectedTotAmount +" "+AutualTotAmount.equals(ExpectedTotAmount));


            ExcelUtil.setCellData(filePath,sheet,i,7,ExpectedTotAmount);


        }
        driver.quit();



    }


    public static double cleanNumber(String text) {
        if (text == null || text.trim().isEmpty()) return 0.0;
        // Removes ₹, commas, and spaces. Turns "₹ 1,05,499" into "105499"
        String cleaned = text.replaceAll("[^\\d.]", "");
        return Double.parseDouble(cleaned);
    }
}
