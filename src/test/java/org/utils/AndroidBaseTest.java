package org.utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.example.pageobject.android.FormPage;
import org.example.utils.AppiumActions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Properties;

/**
 * Unit test for simple App.
 */
public class AndroidBaseTest  extends AppiumActions{

    public AndroidDriver driver;
    public FormPage formPage;
    public AppiumDriverLocalService service;

    @BeforeClass(alwaysRun = true) //need to put alwaysRun = true otherwise this will not run in case selected group run tests
    public void setConfiguration() throws URISyntaxException, IOException {
//->System.getProperty("user.dir")-> /Users/gauri.jamsandekar/IdeaProjects/AppiumFrameworkPractice
        //moved all data to data.properties file and access it here for ipAddress, port, ..
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/src/main/java/org/example/resources/data.properties");
        prop.load(fis);
        service = startService(prop);//defined in AppiumActions

        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("TestPhone");
        options.setApp(System.getProperty("user.dir") + "/src/test/resources/General-Store.apk");
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");

        driver = new AndroidDriver( service.getUrl(),options); //new URI("http://127.0.0.1:4723").toURL()
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        formPage = new FormPage(driver);
    }

    @AfterClass(alwaysRun = true) //need to put alwaysRun = true otherwise this will not run in case selected group run tests
    public void tearDown(){
        if (driver != null) {
            driver.quit();
        }
        if (service != null) {
            service.stop();
        }
    }

}
