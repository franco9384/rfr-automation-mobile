package com.automation.base.appium;

import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;

public class AppiumServer {
    private static final Logger log = (Logger) LoggerFactory.getLogger(AppiumServer.class);
    private AppiumDriverLocalService appiumDriverLocalService;
    private final String defaultTempBaseDir = System.getProperty("java.io.tmpdir");

    public  AppiumServer(){
    }

    public void raiseAppiumServer (String executionUUID, String deviceUUID, Integer port, Boolean disableAppiumLogs){
        log.info("raiseAppiumServer with executionUUID{} and deviceUUID{}",executionUUID, deviceUUID);
        String var10000 = this.defaultTempBaseDir;
        String logsFileName = var10000 + executionUUID.split("-")[0] + "-" + deviceUUID.split("-")[0] + ".log";
        AppiumServiceBuilder serviceBuilder = new AppiumServiceBuilder();
        serviceBuilder.usingPort(port);
        serviceBuilder.withLogFile(new File(logsFileName)).withArgument(GeneralServerFlag.RELAXED_SECURITY);
        this.appiumDriverLocalService = AppiumDriverLocalService.buildService(serviceBuilder);
        this.appiumDriverLocalService.start();
        if(disableAppiumLogs != null && disableAppiumLogs){
            this.appiumDriverLocalService.clearOutPutStreams();
        }
    }
    public  void stopAppiumServer(String  executionUUID){
        log.info("stoppingServer with executionUUID{}", executionUUID);
        this.appiumDriverLocalService.stop();
    }
}
