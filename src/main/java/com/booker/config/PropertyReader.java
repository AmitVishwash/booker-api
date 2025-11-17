package com.booker.config;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertyReader {
    private static Properties properties = null;
    public PropertyReader() throws IOException {
        properties = new Properties();
        properties.load(new FileInputStream(new File("src/test/resources/config.properties")));
    }
    public String getPropertyValue(String key){
        return properties.getProperty(key);
    }
}
