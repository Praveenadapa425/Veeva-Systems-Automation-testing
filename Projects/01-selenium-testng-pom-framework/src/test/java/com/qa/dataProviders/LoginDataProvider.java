package com.qa.dataProviders;

import com.qa.utils.CsvUtils;
import org.testng.annotations.DataProvider;

public class LoginDataProvider {

    @DataProvider(name = "loginData")
    public Object[][] loginDetails(){
        String path = "./src/test/resources/loginData.csv";
        return  CsvUtils.readCSVData(path);
    }
}
