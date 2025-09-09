package org.example.pageobject.android;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.example.utils.AndroidActions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProductsPage extends AndroidActions {

    AndroidDriver driver;
    public ProductsPage(AndroidDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(xpath="(//android.widget.TextView[@resource-id=\"com.androidsample.generalstore:id/productAddCart\"])")
    private List<WebElement> addToCart;

    @AndroidFindBy(id="com.androidsample.generalstore:id/appbar_btn_cart")
    private WebElement cartBtn;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/toolbar_title")
    private WebElement toolBarTitle;

    public void clickOnAddToCartOfItem(int index) throws InterruptedException {
        addToCart.get(index).click();
        Thread.sleep(500);
    }

    public CartPage clickOnGoToCart() throws InterruptedException {
        cartBtn.click();
        waitUntilElementAppears(toolBarTitle, "text", "Cart", driver);
//        Thread.sleep(2000);
        return new CartPage(driver);
    }

    public void scrollToTextItem(String text){
        scrollToTextAndClick(text);
    }
}
