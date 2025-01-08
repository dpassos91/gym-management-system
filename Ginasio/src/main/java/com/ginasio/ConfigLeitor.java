package com.ginasio;

import java.io.FileInputStream;
import java.util.Properties;
import java.util.logging.Logger;

public class ConfigLeitor {
    private final Logger logger = Logger.getLogger(
            Thread.currentThread().getStackTrace()[0].getClassName());

    //This is used to read from properties files and returns properties object
    public Properties initProp() {
        Properties properties = new Properties();
        try {
            FileInputStream fileInputStream = new FileInputStream("src/main/resources/config.properties");
            properties.load(fileInputStream);
        } catch (Exception e) {
            logger.info("Impossível ler ficheiro de propriedades.");
        }
        return properties;
    }

    public String getProperty(String key) {
        ConfigLeitor configReader = new ConfigLeitor();
        Properties properties = configReader.initProp();
        return properties.getProperty(key);
    }
}