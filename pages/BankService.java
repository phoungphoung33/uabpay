package uabpay.pages;


import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import uabpay.utils.AppUtils;

public class BankService {

    private AppUtils utils;
    private AndroidDriver driver;

    public BankService (AndroidDriver driver){
        this.driver= driver;
        this.utils = new AppUtils(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver),this);

    }
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"More\"]")
    private WebElement more;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Service')]")
    private WebElement bankserviceicon;

    public void dobankservice() throws InterruptedException {
    more.click();
    Thread.sleep(1000);
    utils.swipeUpOne(driver);
    Thread.sleep(1000);
    utils.swipeUpOne(driver);
    Thread.sleep(2000);
    bankserviceicon.click();
    }
}
