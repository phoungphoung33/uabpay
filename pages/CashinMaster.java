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

public class CashinMaster {
    // private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(LoginPage.class);
    private AndroidDriver driver;
    private WebDriverWait wait;
    private AppUtils utils;

    public CashinMaster(AndroidDriver driver) {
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
    private WebElement mastercard;

    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement amount;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"CONTINUE\"]")
    private WebElement continuebtn;

    @AndroidFindBy(xpath = "//android.widget.RadioButton[@resource-id=\"card_type_002\"]")
    private WebElement checkbox;

    @AndroidFindBy(xpath ="//android.widget.EditText[@resource-id=\"card_number\"]")
    private WebElement number;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"card_expiry_month\"]")
    private WebElement month;

    @AndroidFindBy(xpath = "//android.widget.CheckedTextView[@resource-id=\"android:id/text1\" and contains(@text,'12')]")
    private WebElement month_12;

    @AndroidFindBy(xpath ="//android.view.View[@resource-id=\"card_expiry_year\"]")
    private WebElement year;

    @AndroidFindBy(xpath = "//android.widget.CheckedTextView[@resource-id=\"android:id/text1\" and contains(@text,'2031')]")
    private WebElement year_31;


    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"card_cvn\"]")
    private WebElement cvn;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Pay\"]")
    private WebElement paybtn;

    public void CashinMaster () throws InterruptedException {
        morebtn.click();
        Thread.sleep(1000);
        cashin.click();
        Thread.sleep(800);
        mastercard.click();
        Thread.sleep(500);
        amount.sendKeys("1000");
        continuebtn.click();
        Thread.sleep(9000);
        checkbox.click();
        Thread.sleep(200);
        number.sendKeys("5555555555554444");
        Thread.sleep(200);
        month.click();
        Thread.sleep(3000);
        month_12.click();
        Thread.sleep(1000);
        year.click();
        Thread.sleep(1000);
        year_31.click();
        Thread.sleep(700);
        cvn.sendKeys("123");
        Thread.sleep(200);
        paybtn.click();
        Thread.sleep(700);
    }
}