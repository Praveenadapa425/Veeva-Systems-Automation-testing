package com.qa.utils;

import org.openqa.selenium.devtools.v156.io.IO;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

public class ConfigurationManager {


    private static volatile ConfigurationManager instance;
    private final Properties prop;

    private ConfigurationManager(){
        prop = new Properties();
        Path filePath = Paths.get(System.getProperty("user.dir"),"src","main","resources","config.properties");

        try(FileInputStream fis = new FileInputStream(filePath.toFile())){
            prop.load(fis);
        }catch(FileNotFoundException e){
            throw new RuntimeException("Failed to locate config.properties at: "+filePath,e);
        }catch (IOException e){
            throw new RuntimeException("Failed to read config.properties, Check file permisssions ",e);
        }
    }

    public static ConfigurationManager getInstance(){
        if(instance == null){
            synchronized (ConfigurationManager.class){
                if(instance == null){
                    instance = new ConfigurationManager();
                }
            }
        }
        return instance;
    }

    public String getProperty(String key){
        String value = prop.getProperty(key);

        if(value == null || value.trim().isEmpty()){
            throw new RuntimeException("Property '" + key + "' is missing or empty in config.properties");
        }
        return value.trim();
    }

    public String getUrl(){
        return getProperty("url");
    }
    public String getBrowser(){
        return getProperty("browser");
    }

}
