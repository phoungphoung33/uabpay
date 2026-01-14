package uabpay.pages;

import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;
import uabpay.utils.AppUtils;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.time.Instant;
import java.util.List;


import java.util.List;

public class NRCpage {
    private AndroidDriver driver;
    private WebDriverWait wait;
    private AppUtils utils;

    public NRCpage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.utils = new AppUtils(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }
    // ================= NRC PAGE LOCATORS =================

    @AndroidFindBy(xpath = "(//android.widget.ImageView)[3]")
    private List<WebElement> nrcDropdownList;
    // Use List to check if element exists without crashing

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"8\"]")
    private WebElement nrcno8;
    //@AndroidFindBy(xpath = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[3]/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[2]/android.view.ViewGroup/android.widget.ImageView")
    @AndroidFindBy(xpath = "(//android.widget.ScrollView//android.widget.ImageView)[3]")
    private WebElement nrcRegionDropdown;



    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@text,'Please enter NRC Number')]")
    private List<WebElement> nrcInputFieldList;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"CONFIRM\"]")
    private List<WebElement> confirmButtonList;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"AHLANA\"]")
    private WebElement ahlana;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"MAKANA\"]")
    private WebElement makana;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"android:id/button2\"]")
    private WebElement touchidno;
    // ================= NRC PAGE ACTIONS =================
    public void enterpasscode(String passcode){
        utils.enterDefaultPasscode();
      //  touchidno.click();

    }
    public void loginNRCpage(String nrcNumber) throws InterruptedException {
        // Wait briefly for the screen to settle
        Thread.sleep(1000);

//        // 1. Tap on the first NRC dropdown
//        System.out.println(nrcDropdownList.get(0));
//        nrcDropdownList.get(0).click();
//        System.out.println("Tapped on NRC field dropdown");
        if (!nrcDropdownList.isEmpty()) {
            // 2. Click the first one
            nrcDropdownList.get(0).click();
            System.out.println("Tapped on NRC field dropdown successfully.");
        } else {
            System.out.println("Warning: NRC dropdown list is empty! Cannot click.");
        }
        utils.scrollUpto8();
        System.out.println("Scroll up to 8 from nrc dropdown list success");
        nrcno8.click();
        System.out.println("choosed nrc number 8 successful");


        // 2. Tap on the specific Region dropdown (ImageView index 8)
        //Instant wait;
        ahlana.click();
        System.out.println("ahlana clicked success");
       // nrcRegionDropdown.click();
        System.out.println("AHLANA clicked success");
       // nrcRegionDropdown.click();
        Thread.sleep(500);
        utils.scrollUptomakana();
        makana.click();

        // 3. Scroll and Click "MAKANA"
        // We use AppUtils scrollToText here if you have it, otherwise:
//        driver.findElement(AppiumBy.androidUIAutomator(
//                "new UiScrollable(new UiSelector().scrollable(true))" +
//                        ".scrollIntoView(new UiSelector().text(\"MAKANA\"))")).click();
        System.out.println("Sroll up to MAKANA success");

        // 4. Enter NRC Number if the field is present
        if (!nrcInputFieldList.isEmpty()) {
            WebElement nrcInput = wait.until(ExpectedConditions.visibilityOf(nrcInputFieldList.get(0)));
            nrcInput.sendKeys(nrcNumber);
            System.out.println("Entered NRC Number: " + nrcNumber);
        }

        // 5. Click Confirm if button is visible
        if (!confirmButtonList.isEmpty()) {
            confirmButtonList.get(0).click();
            System.out.println("Clicked Confirm Button");
        }

        Thread.sleep(1500);


        // 6. Call your passcode method from Utils or locally
       // utils.enterPasscode("121212");

    }
}



