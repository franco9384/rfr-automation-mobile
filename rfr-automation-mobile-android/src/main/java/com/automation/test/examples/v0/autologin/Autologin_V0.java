package com.automation.test.examples.v0.autologin;

import com.automation.base.basetest.BaseTest;
import com.automation.base.common.Common;
import org.testng.annotations.Test;

public class Autologin_V0 extends BaseTest {

    @Test(description = "Primer Flujo Page Factory example")
    void TestLoginApp () {
        Common common = new Common();
        common.activateApp(getDriver());
        System.out.println("Autologin_V0 TestLoginApp started");
    }
}
