package org.utils;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.example.utils.AppiumActions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Properties;

public class iOSBaseTest extends AppiumActions {
    public IOSDriver driver;
    public AppiumDriverLocalService service;

    @BeforeClass
    public void initialConfig() throws URISyntaxException, IOException {
//moved all data to data.properties file and access it here for ipAddress, port, ..
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/src/main/java/org/example/resources/data.properties");
        prop.load(fis);
        service = startService(prop);
        XCUITestOptions options = new XCUITestOptions();
        options.setApp(System.getProperty("user.dir") + "/src/test/resources/UIKitCatalog.app");
        options.setDeviceName("iPhone 16");
        options.setPlatformVersion("18.6");
        options.setWdaLaunchTimeout(Duration.ofSeconds(5));

        driver = new IOSDriver(new URI("http://127.0.0.1:4723").toURL(), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterClass
    public void tearDown(){
        if (driver != null) {
            driver.quit();
        }
        if (service != null) {
            service.stop();
        }
    }
}
