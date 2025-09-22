
package com.automation.base.waits;

import com.automation.base.basetest.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class WaitUtils {
    private static final Logger log = LoggerFactory.getLogger(WaitUtils.class);

    private int EXPLICIT_WAIT;

    public WaitUtils() {
        this.EXPLICIT_WAIT = 15;
    }

    public WaitUtils(Integer explicitWait) {
        this.EXPLICIT_WAIT = explicitWait;
    }

    public void staticWait(long seconds) {
        try {
            TimeUnit.SECONDS.sleep(seconds);
        } catch (InterruptedException e) {
            log.info(e.getMessage());
        }
    }

    public WebDriverWait createWait(int timeToWait) {
        Duration duration = Duration.ofSeconds((long) timeToWait);
        return new WebDriverWait(BaseTest.getDriver(), duration);
    }

    public WebElement waitForVisibility(WebElement element){
        log.info(String.format("Proceed to wait %s seconds until the element turns visible", this.EXPLICIT_WAIT));
        WebDriver webDriver = (WebDriver) BaseTest.driver.get();
        Duration duration = Duration.ofSeconds((long) this.EXPLICIT_WAIT);
        WebDriverWait wait = new WebDriverWait(webDriver, duration);
        wait.until(ExpectedConditions.visibilityOf(element));
        return element;
    }

    public boolean returnIfElementIsDisplayed(WebElement element, int time){
        boolean visible = false;
        try{
            this.createWait(time).until(ExpectedConditions.visibilityOf(element));
            visible = true;
            log.info("Element Displayed -->" + element);
        } catch (Exception error) {
            log.info("Element Not Displayed -->" + element);
        }
        return visible;
    }

    public boolean returnIfElementIsDisplayed(By by, int time){
        boolean visible = false;
        try{
            this.createWait(time).until(ExpectedConditions.visibilityOfElementLocated(by));
            visible = true;
            log.info("Element Displayed");
        } catch (Exception error) {
            log.info("Element Not Displayed");
        }
        return visible;
    }

    public boolean returnIfElementIsEnabled(final WebElement element, int time){
        boolean enabled = false;
        try{
            this.createWait(time).until((ExpectedCondition<Boolean>) driver -> element.isEnabled());
            enabled = true;
            log.info("Element Enabled "+ element);
        } catch (Exception error) {
            log.info("Element Not Enabled");
        }
        return enabled;
    }
}
