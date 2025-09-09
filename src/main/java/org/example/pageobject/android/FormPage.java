package org.example.pageobject.android;

import io.appium.java_client.android.Activity;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.example.utils.AndroidActions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class FormPage extends AndroidActions {

    AndroidDriver driver;

    public FormPage(AndroidDriver driver){
        super(driver); //passing driver to AndroidActions
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }
//locators should be private and actions should be public -> maintaining encapsulation
    @AndroidFindBy(id="com.androidsample.generalstore:id/nameField")
    private WebElement nameField;

    @AndroidFindBy(xpath="//android.widget.RadioButton[@resource-id=\"com.androidsample.generalstore:id/radioMale\"]")
    private WebElement maleOption;

    @AndroidFindBy(id="com.androidsample.generalstore:id/radioFemale")
    private WebElement femaleOption;

    @AndroidFindBy(className="android.widget.Button")
    private WebElement shopBtn;

    @AndroidFindBy(id="com.androidsample.generalstore:id/spinnerCountry")
    private WebElement selectCountryDropDown;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/toolbar_title")
    private WebElement toolBarTitle;

    public void enterName(String text){
        nameField.sendKeys(text);
        driver.hideKeyboard();
    }

    public void selectGender(String text){
        if(text.equals("female"))
            femaleOption.click();
        else
            maleOption.click();
    }

    public void selectCountry(String countryName){
        selectCountryDropDown.click();
        scrollToTextAndClick(countryName);
    }

    public void clickOnShopBtn() throws InterruptedException {
        shopBtn.click();
//        waitUntilElementAppears(toolBarTitle, "text", "Products");
        Thread.sleep(2000);
    }

    public void startActivity(){
        Activity activity = new Activity("com.androidsample.generalstore", "com.androidsample.generalstore.SplashActivity");
        Map<String, String> resMap = new HashMap<>();
        resMap.put("intent", "com.androidsample.generalstore/com.androidsample.generalstore.SplasActivity");
        driver.executeScript("mobile: startActivity",  resMap);
    }

}
