package org.example.utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

//this class will have actions which are common to both android and ios
public abstract class AppiumActions {
    public AppiumDriverLocalService service;

    public AppiumDriverLocalService startService(Properties prop) throws IOException {

    service = new AppiumServiceBuilder()
            .withAppiumJS(new File("/Users/gauri.jamsandekar/node_modules/appium/build/lib/main.js"))
            .withIPAddress(prop.getProperty("ipAddress"))
            .usingPort(Integer.parseInt(prop.getProperty("port")))
            .build();
        service.start();
        return service;
    }

    public void waitUntilElementAppears(WebElement ele, String attribute, String value, WebDriver driver){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));  //WebDriverWait is of selenium support jar. so need to add dependency in pom.xml
        wait.until(ExpectedConditions.attributeContains(ele, attribute, value));
    }

    public String screenCapture(AppiumDriver driver, String testFileName){
        File srcFile = driver.getScreenshotAs(OutputType.FILE);
        File destFile = new File(System.getProperty("user.dir") + "/reports/" + testFileName + ".png") ;
//Add dependency of Apache Commons io to use FileUtils
        try {
            FileUtils.copyFile(srcFile, destFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return destFile.getAbsolutePath();
    }

}
