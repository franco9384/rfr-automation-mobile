package com.automation.base.common;

import com.automation.base.basetest.BaseTest;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.InteractsWithApps;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Common extends BaseTest {
    private static final Logger log = LoggerFactory.getLogger(BaseTest.class);

    public void activateApp(AppiumDriver driver) {
        ((InteractsWithApps) driver).activateApp("com.example");
    }

    public void Click(WebElement webElement) {
        log.info("Clicking on element: " + webElement);
        webElement.click();
    }
}
