package uabpay.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import uabpay.utils.AppUtils;

public class CashIn {

    private AppUtils utils;
    private AndroidDriver driver;

    public CashIn (AndroidDriver driver){
        this.driver= driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver),this);

    }
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"More\"]")
    private WebElement more;

    //@AndroidFindBy(xpath="//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[4]/android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.widget.HorizontalScrollView/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup/android.view.ViewGroup/android.widget.ImageView")
    @AndroidFindBy(xpath = "(//android.widget.ImageView)[2]\n")
    private WebElement eleid;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Over the Counter \"]")
    private WebElement overTheCounter;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"NEW REQUEST\"]")
    private WebElement newrequest;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Select Account\"]")
    private WebElement selectacc;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"09975446233\"]")
    private WebElement chooseaccount;

    @AndroidFindBy(xpath = "//android.widget.EditText[@text=\"Enter Amount\"]")
    private WebElement enteramount;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"NEXT\"]")
    private WebElement next;

    @AndroidFindBy(xpath = "//android.view.View")
    private WebElement testpay;
    public void doCashIn() throws InterruptedException {

        more.click();
        Thread.sleep(2000);



        System.out.println("success click ");
        eleid.click();
        Thread.sleep(1000);

        overTheCounter.click();
        Thread.sleep(1000);

        newrequest.click();
        Thread.sleep(500);

        selectacc.click();
        Thread.sleep(600);

        chooseaccount.click();
        Thread.sleep(500);

        enteramount.sendKeys("10000");
        Thread.sleep(1000);
       // utils.pressEnterKey();
        Thread.sleep(1000);

        next.click();
        Thread.sleep(500);


//

    }
}
