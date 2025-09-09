package org.example.pageobject.ios;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class AlertViewsPage {

    IOSDriver driver;

    public AlertViewsPage( IOSDriver driver){
        super();
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @iOSXCUITFindBy(accessibility = "Text Entry")
    private WebElement textEntry;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField")
    private WebElement textMsg;

    @iOSXCUITFindBy(iOSNsPredicate = "name == \"OK\"")
    private WebElement okButton;

    public void clickOnTextEntryOption(){
        textEntry.click();
    }

    public void enterMsgAndOk(String msg){
        textMsg.sendKeys(msg);
        okButton.click();
    }
}
