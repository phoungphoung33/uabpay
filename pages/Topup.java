package uabpay.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import uabpay.utils.AppUtils;
import org.openqa.selenium.Keys;

import java.security.Key;

public class Topup {

    private AppUtils utils;
    private AndroidDriver driver;

    public Topup(AndroidDriver driver){
        this.driver=driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver),this);
    }

    @AndroidFindBy(xpath = "//android.widget.EditText[@text=\"09975446233\"]")
    private WebElement phonenumber;
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Topup\"]")
    private WebElement topup;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"3000\"]")
    private WebElement topup3000;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"CONTINUE\"]")
    private WebElement continuebtn;

    @AndroidFindBy(xpath = "//android.widget.EditText[@text=\"09 99999999\"]")
    private WebElement enterPhoneno;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"SUBMIT\"]")
    private WebElement submitbtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"DONE\"]")
    private  WebElement done;

    // Helper method defined at class level
    // Helper method defined at class level
    public void pressEnterKey() {
        driver.pressKey(new KeyEvent(AndroidKey.ENTER));
    }

    public void doTopup() throws InterruptedException {
        topup.click();
        Thread.sleep(2000);

        phonenumber.click();
        phonenumber.clear();
        enterPhoneno.sendKeys("09421020561");
        Thread.sleep(3000);
        System.out.println("mobile no enter successfullu");
        //keyboard.enter();
        pressEnterKey();




        topup3000.click();
        Thread.sleep(2000);
        System.out.println("choosen topup 3000 mmk");

        continuebtn.click();
        Thread.sleep(2000);

        submitbtn.click();
        Thread.sleep(1000);

        done.click();
        Thread.sleep(1000);

    }
}
