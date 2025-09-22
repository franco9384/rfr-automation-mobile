package com.automation.base.basetest;

import com.automation.base.appium.AppiumCapabilitiesUtil;
import com.automation.base.appium.AppiumServer;
import com.automation.base.log.LogStreamingUtil;
import com.automation.base.media.VideoUtil;
import com.automation.base.os.OSUtils;
import com.automation.base.process.OSProcess;
import com.automation.base.proxies.ProxyHelper;
import com.automation.base.services.DataSetClient;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.*;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;



public class BaseTest {
    private static final Logger log = LoggerFactory.getLogger(BaseTest.class);
    public static final String MOBILE_DEVICE_ANDROID = "android";
    public static final String MOBILE_DEVICE_IOS = "ios";
    private static final String TEMP_DIR;
    public static final InheritableThreadLocal<AppiumDriver> driver;
    public static String phoneNumber;
    public static String messageAppActivity;
    public static String messageAppActivityId;
    public static Process videoRecordingProcess;
    private static InheritableThreadLocal<ProxyHelper> proxyHelper;
    private AppiumServer appiumServer;
    private String newCommandTimeout;

    public BaseTest() {
    }

    public static String getTestCaseUUID() {
        ITestContext context = Reporter.getCurrentTestResult().getTestContext();
        String testCaseUUID = (String)context.getAttribute("testCaseUUID");
        log.info("testCaseUUID  {}", testCaseUUID);
        return testCaseUUID;
    }

    public static String getDeviceUDID() {
        ITestContext context = Reporter.getCurrentTestResult().getTestContext();
        String deviceUDID = (String)context.getAttribute("deviceUDID");
        log.info("deviceUDID  {}", deviceUDID);
        return deviceUDID;
    }

    public static String getDeviceUUID() {
        ITestContext context = Reporter.getCurrentTestResult().getTestContext();
        String deviceUUID = (String)context.getAttribute("deviceUUID");
        log.info("deviceUUID  {}", deviceUUID);
        return deviceUUID;
    }

    public static AppiumDriver getDriver() {
        return (AppiumDriver) driver.get();
    }

    @BeforeTest(
            alwaysRun = true
    )
    public void loadDataset(ITestContext context) {
        log.info("execute loadDataSet @BeforeTest. DataSuiteId : {}", context.getAttribute("dataSuiteId"));
        if (context.getAttribute("dataSuiteId") != null) {
            String dataSuiteId = String.valueOf(context.getAttribute("dataSuiteId"));
            context.setAttribute("listDatasets", DataSetClient.getDataSetBySuiteId(dataSuiteId));
        }

    }

    @BeforeTest(
            alwaysRun = true
    )
    @Parameters({"deviceName", "platformName", "udid", "ip", "port", "app", "appName", "appPackage", "appActivity", "automationName", "platformVersion", "bundleId", "noReset", "fullReset", "uuid", "phoneNumber", "messageAppActivity", "messageAppActivityId", "groupId", "deviceGroup", "customIp", "language", "locale", "xcodeOrgId", "project", "build", "mjpegServerPort", "wdaLocalPort", "executionUUID", "farmHubType", "proxyPort", "agentPort", "isProxyEnabled", "disableAppiumLogs", "requireVideoAttachments", "requireImages", "requireAppiumServerLog", "requireHarFile", "newCommandTimeout", "waitForAppScript", "idleTimeout"})
    public void beforeSuite(String deviceName, String platformName, String udid, String ip, String port, @Optional String app, @Optional String appIOSName, @Optional String appPackageAndroid, @Optional String appActivityAndroid, @Optional String automationName, @Optional String platformVersion, @Optional String bundleId, @Optional String noReset, @Optional String fullReset, @Optional String uuid, @Optional String phoneNumber, @Optional String messageAppActivity, @Optional String messageAppActivityId, @Optional String groupId, @Optional String deviceGroup, @Optional String customIp, @Optional String language, @Optional String locale, @Optional String xcodeOrgId, @Optional String project, @Optional String build, @Optional Integer mjpegServerPort, @Optional Integer wdaLocalPort, @Optional String executionUUID, @Optional String farmHubType, @Optional String proxyPort, @Optional String agentPort, @Optional Boolean isProxyEnabled, @Optional Boolean disableAppiumLogs, @Optional Boolean requireVideoAttachments, @Optional Boolean requireImages, @Optional Boolean requireAppiumServerLog, @Optional Boolean requireHarFile, @Optional String newCommandTimeout, @Optional String waitForAppScript, @Optional String idleTimeout) throws Exception {
        if (farmHubType != null && !farmHubType.equals("OTHER")) {
            this.appiumServer = new AppiumServer();
            this.appiumServer.raiseAppiumServer(executionUUID, uuid, Integer.parseInt(port), disableAppiumLogs);
        }

        if (farmHubType != null && (farmHubType.equals("DISTRIBUTED") || farmHubType.equals("LOCAL")) && isProxyEnabled != null && isProxyEnabled) {
            proxyHelper.set(ProxyHelper.getInstance());
        }

        log.info("automation_capabilities");
        DesiredCapabilities capabilities = AppiumCapabilitiesUtil.getDesiredCaps(deviceName, platformName, udid, ip, port, app, appIOSName, appPackageAndroid, appActivityAndroid, automationName, platformVersion, bundleId, noReset, fullReset, uuid, phoneNumber, messageAppActivity, messageAppActivityId, groupId, deviceGroup, language, locale, xcodeOrgId, project, build, newCommandTimeout, idleTimeout);
        URL appiumURL = this.getDeviceURL(customIp, farmHubType, ip, port);
        switch (platformName.toLowerCase()) {
            case "ios":
                capabilities.setCapability("platformName", "iOS");
                capabilities.setCapability("autoGrantPermissions", true);
                capabilities.setCapability("language", "es");
                driver.set(this.getDriverForTest(IOSDriver.class, capabilities, appiumURL, wdaLocalPort, waitForAppScript, mjpegServerPort));
                break;
            case "android":
                capabilities.setCapability("autoGrantPermissions", true);
                capabilities.setCapability("language", "es");
                capabilities.setCapability("interactiveDebugging", "true");
                capabilities.setCapability("platformName", "Android");
                driver.set(this.getDriverForTest(AndroidDriver.class, capabilities, appiumURL, (Integer)null, (String)null, (Integer)null));
                break;
            default:
                throw new Exception("Platform " + platformName + " is not supported!");
        }

        if (farmHubType != null && !farmHubType.equals("OTHER") && requireAppiumServerLog != null && requireAppiumServerLog) {
            log.info("#LogStreamingUtil.startBroadcast");
            LogStreamingUtil.startBroadcastLogs(getDriver());
        }

        ITestContext context = Reporter.getCurrentTestResult().getTestContext();
        context.setAttribute(uuid + "driver", driver.get());
        String sessionId = getDriver().getSessionId().toString();
        context.setAttribute("sessionId", sessionId);
        context.getCurrentXmlTest().getAllParameters().put("sessionId", sessionId);
        log.info("#sessionId {}", sessionId);
        log.info("------------------beforeSuite end -------------------");
    }

    private URL getDeviceURL(String customIp, String farmHubType, String ip, String port) throws MalformedURLException, MalformedURLException {
        URL deviceUrl;
        if (farmHubType != null && farmHubType.equals("OTHER") && customIp != null) {
            deviceUrl = new URL(customIp);
        } else {
            deviceUrl = new URL("http://" + ip + ":" + port);
        }

        return deviceUrl;
    }

    private <T> AppiumDriver getDriverForTest(Class<T> driverClazz, DesiredCapabilities capabilities, URL appiumURL, Integer wdaLocalPort, String waitForAppScript, Integer mjpegServerPort) throws Exception {
        Instant startTime = Instant.now();
        int times = 0;
        AppiumDriver appiumDriver = null;
        log.info("appiumURL: {}", appiumURL.toString());

        boolean isDriverAvailable;
        do {
            try {
                if (driverClazz.getName().equals(IOSDriver.class.getName())) {
                    log.info("Raising IOS Port");
                    appiumDriver = new IOSDriver(appiumURL, capabilities);
                } else {
                    log.info("Raising Android Port");
                    appiumDriver = new AndroidDriver(appiumURL, capabilities);
                }

                isDriverAvailable = true;
                Instant endTime = Instant.now();
                Duration totalTime = Duration.between(startTime, endTime);
                log.info("total time to get a new connection in seconds {}", totalTime.getSeconds());
            } catch (Exception e) {
                log.error("######################## Exception  GET DRIVER ################ ", e);
                isDriverAvailable = false;
                ++times;
                log.info("Number od tries to get  connection " + times);
                if (times == 100) {
                    throw new RuntimeException("Cannot get Appium connection after " + times + " times ", e);
                }
            }
        } while(!isDriverAvailable);

        return appiumDriver;
    }

    @BeforeMethod(
            alwaysRun = true
    )
    @Parameters({"udid", "appPackage", "bundleId", "mjpegServerPort", "uuid", "executionUUID", "farmHubType", "proxyPort", "isProxyEnabled", "requireVideoAttachments"})
    public void beforeMethod(String udid, @Optional String appPackage, @Optional String bundleId, @Optional Integer mjpegServerPort, @Optional String deviceUUID, @Optional String executionUUID, @Optional String farmHubType, @Optional String proxyPort, @Optional Boolean isProxyEnabled, @Optional Boolean requireVideoAttachments, ITestResult result, ITestContext context) {
        log.info("#-----------------------beforeMethod start ---------------------------");
        String appBundle = bundleId != null ? bundleId : appPackage;
        Map<String, Object> args = new HashMap();
        args.put("bundleId", appBundle);
        args.put("appId", appBundle);
        context.setAttribute("deviceUUID", deviceUUID);
        context.setAttribute("udid", udid);
        String testUUID = UUID.randomUUID().toString();
        context.setAttribute("testCaseUUID", testUUID);
        String fileName = TEMP_DIR + testUUID + "-" + deviceUUID;
        context.setAttribute("fileName", fileName);
        result.setAttribute("fileName", fileName);
        log.info("#fileName {}", fileName);
        if (farmHubType != null && !farmHubType.equals("OTHER") && requireVideoAttachments != null && requireVideoAttachments) {
            log.info("#MjpegUtil.startStreamingProcess");
            VideoUtil.startVideoRecording(getDriver(), mjpegServerPort, udid);
        }

        log.info("#-----------------------beforeMethod  end ---------------------------");
    }

    @AfterMethod(
            alwaysRun = true
    )
    @Parameters({"udid", "appPackage", "bundleId", "mjpegServerPort", "executionUUID", "farmHubType", "requireVideoAttachments"})
    public void afterMethod(String udid, @Optional String appPackage, @Optional String bundleId, @Optional Integer mjpegServerPort, @Optional String executionUUID, @Optional String farmHubType, @Optional Boolean requireVideoAttachments) throws Exception {
        log.info("#-----------------------afterMethod start ---------------------------");
        String appBundle = bundleId != null ? bundleId : appPackage;
        Map<String, Object> args = new HashMap();
        args.put("bundleId", appBundle);
        args.put("appId", appBundle);
        ((AppiumDriver) driver.get()).executeScript("mobile: terminateApp", new Object[]{Map.ofEntries(Map.entry("bundleId", "com.grability.rappi"), Map.entry("appId", "com.grability.rappi"))});
        log.info("#closeApp");
        if (farmHubType != null && !farmHubType.equals("OTHER") && requireVideoAttachments != null && requireVideoAttachments) {
            log.info("#MjpegUtil.stopStreamingProcess");
            VideoUtil.stopVideoRecording(getDriver());
        }

        log.info("#-----------------------afterMethod end ---------------------------");
    }

    @AfterSuite(
            alwaysRun = true
    )
    @Parameters({"platformName", "executionUUID", "farmHubType", "uuid", "udid", "isProxyEnabled", "proxyPort", "agentPort", "requireAppiumServerLog"})
    public void afterSuite(String platformName, String executionUUID, @Optional String farmHubType, @Optional String uuid, @Optional String udid, @Optional Boolean isProxyEnabled, @Optional String proxyPort, @Optional String agentPort, @Optional Boolean requireAppiumServerLog) {
        if (farmHubType != null && farmHubType.equals("DISTRIBUTED") && isProxyEnabled != null && isProxyEnabled) {
            ((ProxyHelper)proxyHelper.get()).stopProxy();
            log.info("------------------STOP PROXY afterSuite.stopProxyRecording -------------------");
        } else if (farmHubType != null && farmHubType.equals("LOCAL") && isProxyEnabled != null && isProxyEnabled) {
            ((ProxyHelper)proxyHelper.get()).stopProxy();
            OSProcess.executeCommand(OSUtils.getOsType(), new String[]{"networksetup  -setwebproxystate Wi-fi off", "networksetup  -setsecurewebproxystate Wi-fi off"});
        }

        log.info("#-----------------------afterSuite start ---------------------------");
        if (driver.get() != null) {
            if (farmHubType != null && !farmHubType.equals("OTHER") && requireAppiumServerLog != null && requireAppiumServerLog) {
                log.info("#LogStreamingUtil.stopBroadcast");
                LogStreamingUtil.stopBroadcastLogs(getDriver());
            }

            ((AppiumDriver)driver.get()).quit();
        }

        log.info("::::::::<< stop AppiumServer >>:::::::::::");
        if (this.appiumServer != null) {
            this.appiumServer.stopAppiumServer(executionUUID);
        }

        log.info("#-----------------------afterSuite end ---------------------------");
    }

    static {
        String var10000 = System.getProperty("java.io.tmpdir");
        TEMP_DIR = var10000 + File.separator;
        driver = new InheritableThreadLocal();
        proxyHelper = new InheritableThreadLocal();
    }
}

