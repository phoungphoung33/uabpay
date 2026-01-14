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

import javax.swing.plaf.TableHeaderUI;

public class CashinUnion {
    // private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(LoginPage.class);
    private AndroidDriver driver;
    private WebDriverWait wait;
    private AppUtils utils;

    public CashinUnion(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.utils = new AppUtils(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"More\"]")
    private WebElement morebtn;

    @AndroidFindBy(xpath = "(//android.widget.ImageView)[2]")
    private WebElement cashin;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"UNIONPAY \"]")
    private WebElement unionpay;

    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement amount;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"CONTINUE\"]")
    private WebElement continuebtn;

    @AndroidFindBy(xpath = "//android.widget.RadioButton[@resource-id=\"card_type_062\"]")
    private WebElement card_type;

    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"card_number\"]")
    private WebElement card_number;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"card_expiry_month\"]")
    private WebElement expriy_month;

    @AndroidFindBy(xpath = "//android.widget.CheckedTextView[@resource-id=\"android:id/text1\" and contains(@text,'10')]")
    private WebElement month;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"card_expiry_year\"]")
    private WebElement expriy_year;

    @AndroidFindBy(xpath = "//android.widget.CheckedTextView[@resource-id=\"android:id/text1\" and contains(@text,'2029')]")
    private WebElement year;

    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"card_cvn\"]")
    private WebElement card;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Pay\"]")
    private WebElement paybtn;

    public void CashinUnion() throws InterruptedException {
        morebtn.click();
        Thread.sleep(1000);
        cashin.click();
        Thread.sleep(800);
        unionpay.click();
        Thread.sleep(900);
        amount.sendKeys("10000");
        Thread.sleep(600);
        continuebtn.click();
        Thread.sleep(10000);
        card_type.click();
        Thread.sleep(400);
        card_number.sendKeys("6244690201129666");
        Thread.sleep(500);
        expriy_month.click();
        Thread.sleep(700);
        month.click();
        Thread.sleep(600);
        expriy_year.click();
        Thread.sleep(1000);
        year.click();
        Thread.sleep(700);
        card.sendKeys("234");
        Thread.sleep(600);
        paybtn.click();
        Thread.sleep(900);
    }
}