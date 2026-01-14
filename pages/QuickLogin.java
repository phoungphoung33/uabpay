package uabpay.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import net.bytebuddy.build.BuildLogger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import uabpay.utils.AppUtils;
import java.time.Duration;

public class QuickLogin {

    private AndroidDriver driver;
    private WebDriverWait wait;
    private AppUtils utils;

    public QuickLogin(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.utils = new AppUtils(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement phoneField;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"LOG IN\"]")
    private WebElement loginButton;

    public void loginProcess() throws InterruptedException {

        phoneField.clear();
        phoneField.sendKeys("09682043499");
        loginButton.click();
        Thread.sleep(1000);
        utils.enterPasscode("121212");
    }
}