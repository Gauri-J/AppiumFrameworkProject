package org.iOS;

import org.example.pageobject.ios.AlertViewsPage;
import org.example.pageobject.ios.HomePage;
import org.example.pageobject.ios.SteppersPage;
import org.testng.annotations.Test;
import org.utils.iOSBaseTest;

public class UIKitAppTest extends iOSBaseTest {

    @Test
    public void test001(){
        HomePage homePage = new HomePage(driver);
        AlertViewsPage alertViewsPage = homePage.clickOnAlertViewsOption();
        alertViewsPage.clickOnTextEntryOption();
        alertViewsPage.enterMsgAndOk("testing123");

        driver.navigate().back();
    }

    @Test
    public void test002(){
        HomePage homePage = new HomePage(driver);
        SteppersPage stepperPage = homePage.clickOnSteppersOption();
        stepperPage.longClickOnCustomIncrementBtn();
    }

}
