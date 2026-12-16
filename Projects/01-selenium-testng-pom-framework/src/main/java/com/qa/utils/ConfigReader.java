package com.qa.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    public static Properties prop;

    public static String getProperty(String key){
        if(prop == null){
            prop = new Properties();
        }
        try{
            FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\resources\\config.properties");
            prop.load(fis);
        }
        catch (IOException e){
            e.printStackTrace();
        }
        return prop.getProperty(key);
    }
}
