package uabpay.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import uabpay.utils.AppUtils;

public class PayToMerchant {

    private AppUtils utils;
    private AndroidDriver driver;

    public PayToMerchant(AndroidDriver driver){
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver),this);

    }
    //android.view.View
    @AndroidFindBy(xpath = "//android.view.View")
    private WebElement paytoM;

    public void doPayToMerchant() throws InterruptedException {

        paytoM.click();
        Thread.sleep(1000);
    }
}
