package org.example.utils;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.util.Collection;
import java.util.Properties;

public class PropertyReader {

    public static Properties loadProperties() {
        try{
            Properties props = new Properties();
            Collection<File> propertiesFiles;
            propertiesFiles = FileUtils.listFiles(new File("src/main/resources"), new String[]{"properties"}, true);
            propertiesFiles.forEach(file -> {
                try {
                    props.load(FileUtils.openInputStream(file));
                } catch (Exception e) {
                    System.out.println("Error loading properties from file: " + file.getName() + " - " + e.getMessage());
                }
                props.putAll(System.getProperties());
                System.getProperties().putAll(props);
            });
            return props;
        } catch (Exception e) {
            System.out.println("Error loading properties: " + e.getMessage());
            return null;
        }
    }

    public static String getProperty(String key) {
        try {
            return System.getProperty(key);
        } catch (Exception e) {
            System.out.println("Error retrieving property '" + key + "': " + e.getMessage());
            return "";
        }
    }


}
