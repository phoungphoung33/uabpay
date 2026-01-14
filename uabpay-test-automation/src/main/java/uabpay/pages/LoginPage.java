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

import java.util.List;
import org.openqa.selenium.TimeoutException;

public class LoginPage {
   // private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(LoginPage.class);
    private AndroidDriver driver;
    private WebDriverWait wait;
    private AppUtils utils;

    public LoginPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.utils = new AppUtils(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(xpath = "//android.widget.EditText[@text=\"09\"]")
    private WebElement phoneField;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"LOG IN\"]")
    private WebElement loginButton;

    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@text,'Verification')]")
    private WebElement otpFields; // Using List to check if empty

    @AndroidFindBy(id = "android:id/content")
    private WebElement otpAutoFillArea;




    public void loginwithpasscode(){
        loginButton.click();

    }
    public void loginProcess(String phone) throws InterruptedException {
        phoneField.sendKeys(phone);
        loginButton.click();

        // 1. Wait until the OTP field is actually on the screen (Max 20 seconds)

        try {
            WebElement otpElement = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//android.widget.EditText[contains(@text,'Verification')]")));

            // 2. Now that we know it's there, click it
            otpElement.click();

            System.out.println("OTP field located and clicked.");
            utils.goHomeAndOpenUabPay();
            Thread.sleep(1000); // Give the app a moment to switch back
            otpAutoFillArea.click();


        } catch (TimeoutException e) {
            System.out.println("OTP screen did not appear in time! Switching to passcode.");
           // utils.enterPasscode("121212");
        }
    }
}