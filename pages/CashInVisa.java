//package uabpay.pages;
//
//public class CashInVisa {
//}

package uabpay.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import uabpay.utils.AppUtils;

import java.time.Duration;

public class CashInVisa {

    private AndroidDriver driver;
    private WebDriverWait wait;
    private AppUtils utils;

    public CashInVisa(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.utils = new AppUtils(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }


    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"More\"]")
    private WebElement morebtn;

    @AndroidFindBy(xpath = "(//android.widget.ImageView)[2]")
    private WebElement cashin;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Visa/Master Card \"]")
    private WebElement visaMaster;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"expiryMonth\"]")
    private WebElement expMonth;

    //@AndroidFindBy(xpath = "//android.widget.CheckedTextView[@resource-id=\"android:id/text1\" and @text=\"12\"]")
    @AndroidFindBy(xpath = "//android.widget.ListView//android.widget.CheckedTextView[@text='12']\n")
    private WebElement twelve;

    public void docashinVISA() throws InterruptedException {
        morebtn.click();
        Thread.sleep(1000);
        System.out.println("More click success");
        cashin.click();
        Thread.sleep(1000);
        System.out.println("Cashin click success");
        Thread.sleep(1000);
        visaMaster.click();
        Thread.sleep(1000);
         expMonth.click();
        Thread.sleep(1000);
        utils.scrollUp();
        twelve.click();



    }
}


