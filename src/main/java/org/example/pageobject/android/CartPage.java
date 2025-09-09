package org.example.pageobject.android;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.example.utils.AndroidActions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage extends AndroidActions {
    AndroidDriver driver;
    public CartPage(AndroidDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(className="android.widget.CheckBox")
    private WebElement checkBox;

    @AndroidFindBy(id="com.androidsample.generalstore:id/totalAmountLbl")
    private WebElement totalAmount;

    @AndroidFindBy(id="com.androidsample.generalstore:id/btnProceed")
    private WebElement proceedBtn;

    @AndroidFindBy(id="com.androidsample.generalstore:id/productPrice")
    private List<WebElement> priceOfProductsAddedToCart;

    @AndroidFindBy(id="com.androidsample.generalstore:id/termsButton")
    private WebElement termsNConditions;

    @AndroidFindBy(id="android:id/button1")
    private WebElement closeTermsDialog;

    public Double totalAmount(){
        //check total count is correct by adding cost of each element
        Double totalPrice = 0.0;
        for(int i = 0; i < priceOfProductsAddedToCart.size(); i++) {
            String productPriceText = priceOfProductsAddedToCart.get(i).getText();
            Double productPrice = Double.parseDouble(productPriceText.substring(1)) ;
            totalPrice = totalPrice + productPrice;
        }
        return totalPrice;
    }
    public  Double totalDisplayedAmount(){
        Double totalPurchasePrice = Double.parseDouble(totalAmount.getText().substring(1)) ;
        return totalPurchasePrice;
    }

    public void acceptTermsNConditions(){
        longPressAction(termsNConditions);
        closeTermsDialog.click();
    }

    public void completePurchase(){
        checkBox.click();
        proceedBtn.click();
    }


}
