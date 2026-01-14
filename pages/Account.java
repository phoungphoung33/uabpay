package uabpay.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import uabpay.utils.AppUtils;

public class Account {

    private AppUtils utils;
    private AndroidDriver driver;

    public Account(AndroidDriver driver){
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver),this);
    }

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Account\"]")
    private WebElement account;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Language Selection\"]")
    private  WebElement languageselection;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"မြန်မာ\"]")
    private WebElement mm;

    //@AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup")
    @AndroidFindBy(xpath = "//*[@resource-id=\"android:id/content\"]//android.widget.ImageView\n")
    private WebElement back;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"ထွက်ရန်\"]")
    private WebElement exit;

    @AndroidFindBy(id="android:id/button1")
    private WebElement id;

    public void doaccount() throws InterruptedException {
        account.click();
        Thread.sleep(1000);

        languageselection.click();
        Thread.sleep(1000);

        mm.click();
        Thread.sleep(1000);

        back.click();
        Thread.sleep(500);

        exit.click();
        Thread.sleep(500);

        id.click();
        Thread.sleep(1000);





    }
}
