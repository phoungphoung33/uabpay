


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

public class CashinBank {

    private AndroidDriver driver;
    private WebDriverWait wait;
    private AppUtils utils;

    public CashinBank(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.utils = new AppUtils(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"More\"]")
    private WebElement morebtn;

    @AndroidFindBy(xpath = "(//android.widget.ImageView)[2]")
    private WebElement cashin;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Bank Accounts \"]")
    private WebElement bank_account;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Bank\"]")
    private WebElement bank;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"uab\"]")
    private WebElement uab;

    @AndroidFindBy(xpath ="(//android.widget.ScrollView//android.widget.EditText)[2]")
    private WebElement acc_number;

    @AndroidFindBy(xpath = "(//android.widget.ScrollView//android.widget.EditText)[3]")
    private WebElement nick_name;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"NEXT\"]")
    private WebElement next_btn;

    @AndroidFindBy(xpath = "//android.widget.EditText[@text=\"Verification Code\"]")
    private WebElement code;



    public void doCashinBank() throws InterruptedException {
        morebtn.click();
        Thread.sleep(1000);
        System.out.println("More click success");
        cashin.click();
        Thread.sleep(1000);
        System.out.println("Cashin click success");
        bank_account.click();
        Thread.sleep(1000);
        System.out.println("BankAcc click success");
        bank.click();
        Thread.sleep(100);
        System.out.println("bank click success");
        uab.click();
        Thread.sleep(1000);
        System.out.println("uab click success");
        acc_number.sendKeys("10010243458");
        Thread.sleep(1000);
        System.out.println(" account number sendkey success");
        nick_name.sendKeys("Zaw Ye Naung");
        Thread.sleep(1000);
        System.out.println("nick name sendkey ZYN is  success");
        next_btn.click();
        Thread.sleep(1000);
        System.out.println("Next click success");
        code.click();
        Thread.sleep(1000);
        System.out.println("code click success");
        utils.verifyOTP();
        Thread.sleep(1000);
        System.out.println("otp click success");

    }
}