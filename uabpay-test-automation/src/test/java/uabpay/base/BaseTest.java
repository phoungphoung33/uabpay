package uabpay.base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.net.URI;
import java.time.Duration;

public class BaseTest {
    protected AndroidDriver driver;
    protected WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setDeviceName("Redmi Note 8 pro");
        options.setPlatformVersion("11");
        options.setAutomationName("UiAutomator2");
        options.setCapability("ignoreHiddenApiPolicyError", true);
        options.setCapability("newCommandTimeout", 300);

        try {
            driver = new AndroidDriver(URI.create("http://127.0.0.1:4723/").toURL(), options);
        } catch (Exception e) {
            throw new RuntimeException("Driver initialization failed", e);
        }
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}