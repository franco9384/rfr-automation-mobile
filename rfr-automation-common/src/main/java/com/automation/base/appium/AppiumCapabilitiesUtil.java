package com.automation.base.appium;

import com.automation.base.basetest.BaseTest;
import com.automation.base.os.OSType;
import com.automation.base.os.OSUtils;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class AppiumCapabilitiesUtil {

    private static final Logger log = LoggerFactory.getLogger(AppiumCapabilitiesUtil.class);

    public AppiumCapabilitiesUtil() {
    }


    public static DesiredCapabilities getDesiredCaps(
            String deviceName, String platformName, String udid, String ip,
            String port, String app, String appIOSName, String appPackageAndroid,
            String appActivityAndroid, String automationName, String platformVersion,
            String bundleId, String noReset, String fullReset, String uuid,
            String phoneNumber, String messageAppActivity, String messageAppActivityId,
            String groupId, String deviceGroup, String language, String locale,
            String xcodeOrgId, String project, String build, String newCommandTimeout,
            String idleTimeout) {
        BaseTest.phoneNumber = phoneNumber;
        BaseTest.messageAppActivityId = messageAppActivityId;
        BaseTest.messageAppActivity = messageAppActivity;
        final DesiredCapabilities capabilities = new DesiredCapabilities();
        if (platformName != null) {
            log.info("platformName: {}", platformName);
        }


        if (ip != null) {
            log.info("ip: {}", ip);
        }


        if (port != null) {
            log.info("port: {}", port);
        }


        if (appIOSName != null) {
            log.info("appName: {}", appIOSName);
        }


        if (appPackageAndroid != null) {
            log.info("appPackage: {}", appPackageAndroid);
            capabilities.setCapability("appPackage", appPackageAndroid);
        }


        if (appActivityAndroid != null) {
            log.info("appActivity: {}", appActivityAndroid);
            capabilities.setCapability("appActivity", appActivityAndroid);
        }


        if (udid != null) {
            log.info("udid: {}", udid);
            if (udid != "BrowserStack") {
                capabilities.setCapability("udid", udid);
            }
        }


        if (project != null) {
            log.info("project: {}", project);
            capabilities.setCapability("project", project);
        }


        if (build != null) {
            log.info("build: {}", build);
            capabilities.setCapability("build", build);
        }


        if (language != null) {
            log.info("language: {}", language);
            capabilities.setCapability("language", language);
        }


        if (xcodeOrgId != null) {
            log.info("xcodeOrgId: {}", xcodeOrgId);
            capabilities.setCapability("xcodeOrgId", xcodeOrgId);
        }


        if (locale != null) {
            log.info("locale: {}", locale);
            capabilities.setCapability("locale", locale);
        }


        if (groupId != null) {
            log.info("groupId: {}", groupId);
            capabilities.setCapability("groupId", groupId);
        }


        if (deviceGroup != null) {
            log.info("deviceGroup: {}", deviceGroup);
            capabilities.setCapability("deviceGroup", deviceGroup);
        }


        if (uuid != null) {
            log.info("uuid: {}", uuid);
            capabilities.setCapability("uuid", uuid);
        }


        if (deviceName != null) {
            log.info("deviceName: {}", deviceName);
            capabilities.setCapability("deviceName", deviceName);
        }


        if (app != null) {
            log.info("app: {}", app);
            capabilities.setCapability("app", app);
        }


        if (automationName != null && !OSUtils.getOsType().equals(OSType.WINDOWS)) {
            log.info("automationName: {}", automationName);
            capabilities.setCapability("automationName", automationName);
        }


        if (platformVersion != null) {
            log.info("platformVersion: {}", platformVersion);
            capabilities.setCapability("platformVersion", platformVersion);
        }


        if (bundleId != null) {
            log.info("bundleId: {}", bundleId);
            capabilities.setCapability("bundleId", bundleId);
        }


        if (noReset != null) {
            log.info("noReset: {}", noReset);
            capabilities.setCapability("noReset", Boolean.valueOf(noReset));
        }


        if (fullReset != null) {
            log.info("fullReset: {}", fullReset);
            capabilities.setCapability("fullReset", Boolean.valueOf(fullReset));
        }


        if (newCommandTimeout != null) {
            log.info("newCommandTimeout: {}", newCommandTimeout);
            capabilities.setCapability("newCommandTimeout", newCommandTimeout);
        }


        if (idleTimeout != null) {
            log.info("idleTimeout: {}", idleTimeout);
            capabilities.setCapability("idleTimeout", idleTimeout);
        }


        if (BaseTest.phoneNumber != null) {
            log.info("phoneNumber: {}", BaseTest.phoneNumber);
        }


        if (BaseTest.messageAppActivity != null) {
            log.info("messageAppActivity: {}", BaseTest.messageAppActivity);
        }


        if (BaseTest.messageAppActivityId != null) {
            log.info("messageAppActivityId: {}", BaseTest.messageAppActivityId);
        }


        return capabilities;
    }


}
