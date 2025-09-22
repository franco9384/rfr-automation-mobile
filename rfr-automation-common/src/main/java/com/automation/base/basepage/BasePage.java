package com.automation.base.basepage;

import com.automation.base.basetest.BaseTest;
import com.automation.base.waits.WaitUtils;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.List;

import static java.time.Duration.ofMillis;

public class BasePage extends BaseTest {
    private static final Logger log = LoggerFactory.getLogger(WaitUtils.class);
    private static final PointerInput FINGER = new PointerInput(PointerInput.Kind.TOUCH,"FINGER");
    private WaitUtils waitUtils;
    private int timeOut = 15;

    public BasePage() {
    }

    // Busca un texto determinado y le da clic
    public boolean findTextOnList(List<WebElement> mobileElement, String textTosearch) throws Exception {
        for (int i = 0; i < mobileElement.size(); ++i) {
            if (((WebElement) mobileElement.get(i)).getText().equals(textTosearch)) {
                ((WebElement) mobileElement.get(i)).click();
                return true;
            }
        }
        throw new Exception("The element " + textTosearch + "does not exist on screen");
    }

    // Toma el text de un elemento
    public String gettext(WebElement element) {
        this.waitUtils.waitForVisibility(element);
        return element.getText();
    }

    public WebElement findElement(WebElement webElement) throws Exception {
        try {
            waitUtils.createWait(timeOut).until(ExpectedConditions.visibilityOf(webElement));
            return webElement;
        } catch (Exception error) {
            throw new Exception("The element " + webElement.toString().toUpperCase() + "Does not exist on screen");}
    }

    public boolean scrollToElement(WebElement element, double start, double end, int maxScroll){
        log.info(String.format("Proceed to scroll %s times to found the element"));
        boolean found = waitUtils.returnIfElementIsDisplayed(element, 3);
        for(int i = 0; !found && i <  maxScroll; ++i) {
          this.scrollOnPageUp(0.5,0.3);
          found = waitUtils.returnIfElementIsDisplayed(element, 3);
        }
        return found;
    }
    public void flowCompleteTap(WebElement mobileElement, String message){
        try{
            if(this.scrollToElement(mobileElement, 0.8,0.2,3)){
                if(waitUtils.returnIfElementIsDisplayed(mobileElement,3)){
                    mobileElement.click();
                    log.info(String.format(message), true);
                }
            }else {
                throw new Exception();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public void scrollOnPageUp(double init, double fin) {
        Dimension dimension = getDriver().manage().window().getSize();
        Point start = new Point((int) ((double) dimension.width * init), (int)  ((double) dimension.height * 0.8));
        Point end = new Point((int) ((double) dimension.width * fin), (int)  ((double) dimension.height * 0.1));
        doSwipe(getDriver(), start, end, 2000);
    }

    public static void doSwipe(AppiumDriver driver, Point start, Point end, int duration){
        Sequence swipe = new Sequence(FINGER,1)
                .addAction(FINGER.createPointerMove(ofMillis(0), PointerInput.Origin.viewport(), start.getX(), start.getY()))
                .addAction(FINGER.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(FINGER.createPointerMove(ofMillis(duration), PointerInput.Origin.viewport(),end.getX(), end.getY()))
                .addAction(FINGER.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Arrays.asList(swipe));
    }

}
