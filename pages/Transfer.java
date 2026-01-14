package uabpay.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import uabpay.utils.AppUtils;

public class Transfer {
    private AppUtils utils;

    AndroidDriver driver;

    public Transfer(AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Transfer\"]")
    private WebElement transferMenu;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Select Account\"])")
    private WebElement selectAccountTo;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Phoung Phoung\"]")
    private WebElement transferToAccount;

    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement amountField;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Select Account\"]")
    private WebElement selectAccountFrom;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Savings Account 10010243458\"]")
    private WebElement transferFromAccount;

    @AndroidFindBy(xpath = "(//android.widget.EditText)[2]")
    private WebElement remarkField;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"CONTINUE\"]")
    private WebElement continueBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"CONFIRM\"]")
    private WebElement confirmBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"BACK TO HOME\"]")
    public WebElement backToHomeBtn;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"android:id/button2\"]")
    private WebElement touchidno;

    public void doTransfer() throws InterruptedException {

        transferMenu.click();
        Thread.sleep(2000);

        selectAccountTo.click();
        Thread.sleep(2000);

        transferToAccount.click();
        Thread.sleep(2000);

        amountField.sendKeys("1000");

        selectAccountFrom.click();
        Thread.sleep(2000);

        transferFromAccount.click();

        remarkField.sendKeys("Testing");

        continueBtn.click();
        Thread.sleep(2000);

        confirmBtn.click();
        Thread.sleep(2000);
        System.out.println("Call enter passcode");
        //call passocde





    }
    public void backtoHome(){
        backToHomeBtn.click();
    }


//    public void enterpasscode(String passcode) throws InterruptedException {
//        System.out.println("11111");
//        utils.enterDefaultPasscode();
//        System.out.println("2222222");
//        //touchidno.click();
//        Thread.sleep(500);
//        System.out.println("Enter passcode success");
//
//
//    }
}

