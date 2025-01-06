package com.ginasio;

import java.io.FileInputStream;
import java.util.Properties;
import java.util.logging.Logger;

//TODO
// As mensagens não deveriam estar em PT?
public class ConfigReader {
    private final Logger logger = Logger.getLogger(
            Thread.currentThread().getStackTrace()[0].getClassName());

    //This is used to read from properties files and returns properties object
    public Properties initProp() {
        Properties properties = new Properties();
        try {
            FileInputStream fileInputStream = new FileInputStream("src/main/resources/config.properties");
            properties.load(fileInputStream);
        } catch (Exception e) {
            logger.info("Unable to read Properties file.");
        }
        return properties;
    }

    public String getProperty(String key) {
        ConfigReader configReader = new ConfigReader();
        Properties properties = configReader.initProp();    // Reading from config properties file
        return properties.getProperty(key);
    }
}