package com.automation.page.autologin;

import com.automation.base.basepage.BasePage;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

import static com.automation.base.basetest.BaseTest.driver;


public class PageAutologin_V0 {

    private final SoftAssert softAssert;
    private final BasePage basePage;

    // Locator para el campo de email
    @FindBy(id = "edit_text_email_area")
    private WebElement inputEmail;

    // Constructor
    public PageAutologin_V0(BasePage basePage) {
        PageFactory.initElements(new AppiumFieldDecorator(driver.get(), Duration.ofSeconds(20)), this);
        softAssert = new SoftAssert();
        this.basePage = basePage;
    }

    // Método para completar un flujo de autologin (ejemplo)
    public void flowCompleteTap(String email) {
        inputEmail.sendKeys(email);
        // Aquí puedes agregar más pasos del flujo si los conoces
    }

    // Método de validación (ejemplo)
    public void assertEmailFieldVisible() {
        softAssert.assertTrue(inputEmail.isDisplayed(), "El campo de email no está visible");
        softAssert.assertAll(); // ejecuta las aserciones acumuladas
    }
}
<<<<<<< Updated upstream
=======

>>>>>>> Stashed changes
