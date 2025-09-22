package com.automation.base.properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Optional;
import java.util.Properties;

public class PropertiesLoader {
    private Properties properties;
    private static final Logger log = LoggerFactory.getLogger(PropertiesLoader.class);


    private String[] parseProperty(String property) {
        return property.replace("${", "").replace("}", "").split(":-");
    }


    private PropertiesLoader() {
        log.info("Load properties from file");
        ClassLoader classLoader = this.getClass().getClassLoader();


        try (InputStream input = classLoader.getResourceAsStream("super-auto-mobile-common.properties")) {
            this.properties = new Properties();
            this.properties.load(input);
            log.info("Cantidad propiedades {}", this.properties.size());
            String automationUrl = (String) Optional.ofNullable(System.getenv("AUTOMATION_URL")).orElse(this.parseProperty(this.properties.getProperty("automation.url"))[1]);
            String payloadsSuiteDatasetUrl = (String)Optional.ofNullable(System.getenv("PAYLOADS_SUITE_DATASET_URL")).orElse(this.parseProperty(this.properties.getProperty("service.auto.payloads.suite.dataset.url"))[1]);
            String payloadsDatasetUrl = (String)Optional.ofNullable(System.getenv("PAYLOADS_DATASET_URL")).orElse(this.parseProperty(this.properties.getProperty("service.auto.payloads.dataset.url"))[1]);
            this.properties.setProperty("automation.url", automationUrl);
            this.properties.setProperty("service.auto.payloads.suite.dataset.url", payloadsSuiteDatasetUrl);
            this.properties.setProperty("service.auto.payloads.dataset.url", payloadsDatasetUrl);
        } catch (IOException ex) {
            log.error("Error: {} ", ex.getMessage());
            ex.printStackTrace();
        }


    }


    public Properties getProperties() {
        return this.properties;
    }


    public static PropertiesLoader getInstance() {
        return PropertiesLoader.SingletonHelper._properties;
    }


    private static class SingletonHelper {
        private static final PropertiesLoader _properties = new PropertiesLoader();


        private SingletonHelper() {
        }
    }
}


