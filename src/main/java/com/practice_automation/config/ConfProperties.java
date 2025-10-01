package com.practice_automation.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public final class ConfProperties {
    private static FileInputStream fileInputStream;
    private static Properties PROPERTIES;

    private ConfProperties() {
    }

    static {
        try {
            fileInputStream = new FileInputStream("src/main/resources/conf.properties");
            PROPERTIES = new Properties();
            PROPERTIES.load(fileInputStream);

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static String getProperties(String key) {
        return PROPERTIES.getProperty(key);
    }
}
