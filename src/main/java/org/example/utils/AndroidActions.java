package org.example.utils;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class AndroidActions extends AppiumActions{

    AndroidDriver driver;

    public AndroidActions(AndroidDriver driver) {
        this.driver = driver;
    }

    public void longPressAction(WebElement elementId){
        Map<String, Object> resMap = new HashMap<>();
        resMap.put("elementId", ((RemoteWebElement) elementId).getId());
        resMap.put("duration", 2000);
        driver.executeScript("mobile: longClickGesture", resMap);
    }

    public void scrollToTextAndClick(String name){
        driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\""+name+"\"))")).click();
    }

    public void scrollToEndAction(WebElement elementId){
        boolean canScrollMore ;
        Map<String, Object> resMap = new HashMap<>();
        resMap.put("left", 100);
        resMap.put("top", 100);
        resMap.put("width", 200);
        resMap.put("height", 200);
        resMap.put("percent", 3.0);
        resMap.put("direction", "down");

        do {
            canScrollMore = (boolean) driver.executeScript("mobile: scrollGesture", resMap);
        }while(canScrollMore);
    }

}
