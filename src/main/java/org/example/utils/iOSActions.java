package org.example.utils;

import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import java.util.HashMap;
import java.util.Map;

public class iOSActions  extends AppiumActions{

    IOSDriver driver;

    public iOSActions(IOSDriver driver){
        this.driver = driver;
    }

    public void longPressAction(WebElement elementId){
        Map<String, Object> resMap = new HashMap<>();
        resMap.put("elementId", ((RemoteWebElement) elementId).getId());
        resMap.put("duration", 5);
        driver.executeScript("mobile: touchAndHold", resMap);
    }
}
