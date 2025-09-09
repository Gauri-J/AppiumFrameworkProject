package org.example.pageobject.ios;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

    IOSDriver driver;

    public HomePage( IOSDriver driver){
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @iOSXCUITFindBy(xpath="//XCUIElementTypeTable/XCUIElementTypeCell[2]/XCUIElementTypeOther[1]/XCUIElementTypeOther")
    private WebElement alertViews;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeTable/XCUIElementTypeCell[13]/XCUIElementTypeOther[1]/XCUIElementTypeOther")
    private WebElement steppers;

    public AlertViewsPage clickOnAlertViewsOption(){
        alertViews.click();
        return new AlertViewsPage(driver);
    }

    public SteppersPage clickOnSteppersOption(){
        steppers.click();
        return new SteppersPage(driver);
    }

}
