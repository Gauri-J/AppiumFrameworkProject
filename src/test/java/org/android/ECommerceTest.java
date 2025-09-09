package org.android;


import org.example.pageobject.android.CartPage;
import org.example.pageobject.android.ProductsPage;
import org.example.utils.AndroidActions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.utils.AndroidBaseTest;

public class ECommerceTest extends AndroidBaseTest {

    @BeforeMethod(alwaysRun = true)
    public void preSetup(){
        formPage.startActivity(); //not working in this app
    }

    @Test(dataProvider = "getData", groups = {"SelectedTests"})
    public void tc01_login(String countryName, String gender, String name) throws InterruptedException {
//        FormPage formPage = new FormPage(driver);
        formPage.selectCountry(countryName);
        formPage.selectGender(gender);
        formPage.enterName(name);
        formPage.clickOnShopBtn();

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.clickOnAddToCartOfItem(0);
        productsPage.clickOnAddToCartOfItem(1);

        CartPage cartPage = productsPage.clickOnGoToCart();
        Assert.assertEquals(cartPage.totalDisplayedAmount(), cartPage.totalAmount());
        cartPage.acceptTermsNConditions();
        cartPage.completePurchase();
        Thread.sleep(2000);
    }

    @Test()
    public void tc02_login() throws InterruptedException {
//        FormPage formPage = new FormPage(driver);
        formPage.selectCountry("Argentina");
        formPage.selectGender("male");
        formPage.enterName("Yoyo Singh");
        formPage.clickOnShopBtn();

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.scrollToTextAndClick("Air Jordan 9 Retro");
        productsPage.clickOnAddToCartOfItem(0);
    }

    @DataProvider
    public Object[][] getData(){
        return new Object [][] { {"Bahamas", "female", "Rani Mukherjee"} };//, {"Argentina", "male", "Yoyo Honey Singh"}
    }


}
