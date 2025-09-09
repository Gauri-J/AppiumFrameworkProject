package org.example.pageobject.ios;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.example.utils.iOSActions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class SteppersPage extends iOSActions {
    IOSDriver driver;

    public SteppersPage( IOSDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`name == \"Increment\"`][3]")
    private WebElement customIncrementBtn;

    public void longClickOnCustomIncrementBtn(){
        longPressAction(customIncrementBtn);
    }
}
