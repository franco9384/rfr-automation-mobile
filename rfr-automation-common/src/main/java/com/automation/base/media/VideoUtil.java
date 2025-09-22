package com.automation.base.media;

import com.automation.base.basetest.BaseTest;
import com.automation.base.os.OSType;
import com.automation.base.os.OSUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidStartScreenRecordingOptions;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.IOSStartScreenRecordingOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;


public class VideoUtil {
    private static final Logger log = LoggerFactory.getLogger(VideoUtil.class);
    private static String defaultBaseDir;


    public VideoUtil() {
    }


    public static void startVideoRecording(AppiumDriver driver, Integer mjpegPortAndroid, String udid) {
        log.info("starting recording process ...");
        if (driver instanceof AndroidDriver) {
            log.info("driver instance is Android");
            if (OSUtils.getOsType().equals(OSType.WINDOWS)) {
                log.info("executing on Windows OS");
                String testCaseUUID = BaseTest.getTestCaseUUID();
                String deviceUUID = BaseTest.getDeviceUUID();
                String fileName = defaultBaseDir + testCaseUUID + "-" + deviceUUID;
                String fullFileName = fileName + ".mkv";
                StringBuilder streamingCommand = new StringBuilder();
                streamingCommand.append("scrcpy --serial " + udid + " --bit-rate 2M --max-size 800 --max-fps 15  --no-display --record " + fullFileName);
                Runnable runnable = () -> {
                    try {
                        log.info("Executing command to record screen {}", streamingCommand);
                        BaseTest.videoRecordingProcess = Runtime.getRuntime().exec(streamingCommand.toString());
                    } catch (IOException e) {
                        log.error("Executing command to recording screen error");
                        e.printStackTrace();
                    }


                };
                Thread thread = new Thread(runnable);
                thread.setPriority(10);
                thread.start();
            } else {
                Map<String, Object> args = new HashMap();
                args.put("quality", 32);
                args.put("port", mjpegPortAndroid);
                args.put("bitRate", 100000);
                driver.executeScript("mobile: startScreenStreaming", new Object[]{args});
                AndroidStartScreenRecordingOptions recordingOptions = (new AndroidStartScreenRecordingOptions()).withBitRate(500000);
                AndroidDriver androidDriver = (AndroidDriver)driver;
                androidDriver.startRecordingScreen(recordingOptions);
                log.info("#NEW ANDROID");
            }
        } else if (driver instanceof IOSDriver) {
            log.info("driver instance is iOS");
            IOSStartScreenRecordingOptions iosOptionsRecord = (new IOSStartScreenRecordingOptions()).withVideoQuality(IOSStartScreenRecordingOptions.VideoQuality.LOW).withVideoScale("1280:720").withVideoType("h264").withFps(40);
            IOSDriver iosDriver = (IOSDriver)driver;
            iosDriver.startRecordingScreen(iosOptionsRecord);
        }


    }


    public static void stopVideoRecording(AppiumDriver driver) {
        if (driver instanceof AndroidDriver) {
            log.info("driver instance is Android");
            if (OSUtils.getOsType().equals(OSType.WINDOWS)) {
                log.info("executing on Windows OS");
                if (BaseTest.videoRecordingProcess != null) {
                    try {
                        BaseTest.videoRecordingProcess.destroy();
                        Thread.sleep(2000L);
                        BaseTest.videoRecordingProcess.destroyForcibly();
                        String testCaseUUID = BaseTest.getTestCaseUUID();
                        String deviceUUID = BaseTest.getDeviceUUID();
                        String fileName = defaultBaseDir + testCaseUUID + "-" + deviceUUID;
                        String fullFileNameMp4 = fileName + ".mp4";
                        String fullFileName = fileName + ".mkv";
                        StringBuilder streamingCommand = new StringBuilder();
                        streamingCommand.append("ffmpeg -i " + fullFileName + " -codec copy " + fullFileNameMp4);
                        log.info("Converting mkv file to mp4 with command {}", streamingCommand);
                        Process process = Runtime.getRuntime().exec(streamingCommand.toString());
                        process.waitFor();
                        log.info("Conversion done!");
                    } catch (Exception e) {
                        log.error("Executing command to stop recording failed");
                        e.printStackTrace();
                    }
                }
            } else {
                driver.executeScript("mobile: stopScreenStreaming", new Object[0]);
                AndroidDriver androidDriver = (AndroidDriver)driver;
                String base64AndroidVideo = androidDriver.stopRecordingScreen();
                generateFile(base64AndroidVideo);
            }


            log.info("Android video stopped");
        } else if (driver instanceof IOSDriver) {
            log.info("driver instance is iOS");
            IOSDriver iosDriver = (IOSDriver)driver;
            String base64IosVideo = iosDriver.stopRecordingScreen();
            generateFile(base64IosVideo);
        }


        log.info("iOS video stopped");
    }


    private static void generateFile(String base64AndroidVideo) {
        log.info("#generateFile");
        String tescaseUUID = BaseTest.getTestCaseUUID();
        String deviceUUID = BaseTest.getDeviceUUID();
        log.info("#tescaseUUID {}", tescaseUUID);
        log.info("#deviceUUID {}", deviceUUID);
        String fileName = defaultBaseDir + tescaseUUID + "-" + deviceUUID;
        String fullFileName = fileName + ".mp4";
        log.info("fullFileName {}", fullFileName);
        byte[] decodedImg = Base64.getDecoder().decode(base64AndroidVideo.getBytes(StandardCharsets.UTF_8));
        Path destinationFile = Paths.get(fullFileName);


        try {
            Files.write(destinationFile, decodedImg, new OpenOption[0]);
            log.info("#Writing video evidence ");
        } catch (IOException e) {
            e.printStackTrace();
        }


    }


    static {
        String var10000 = System.getProperty("java.io.tmpdir");
        defaultBaseDir = var10000 + File.separator;
    }
}



