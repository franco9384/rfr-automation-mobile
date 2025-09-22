package com.automation.base.log;

import io.appium.java_client.AppiumDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LogStreamingUtil {
    private static final Logger log = LoggerFactory.getLogger(LogStreamingUtil.class);


    public LogStreamingUtil() {
    }


    public static void startBroadcastLogs(AppiumDriver driver) {
        driver.executeScript("mobile:startLogsBroadcast", new Object[0]);
        log.info("starting logs broadcast ");
    }


    public static void stopBroadcastLogs(AppiumDriver driver) {
        driver.executeScript("mobile:stopLogsBroadcast", new Object[0]);
        log.info("stopping logs broadcast ");
    }
}


