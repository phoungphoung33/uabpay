//import io.appium.java_client.AppiumBy;
//import io.appium.java_client.android.AndroidDriver;
//import io.appium.java_client.android.nativekey.AndroidKey;
//import io.appium.java_client.android.nativekey.KeyEvent;
//import io.appium.java_client.android.options.UiAutomator2Options;
//import org.openqa.selenium.By;
//import org.openqa.selenium.NoSuchElementException;
//import org.openqa.selenium.TimeoutException;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//import java.net.URI;
//import java.time.Duration;
//
//public class Phounguabpay {
//
//    private static final Logger log = LoggerFactory.getLogger(Phounguabpay.class);
//    static AndroidDriver driver;
//    static WebDriverWait wait;
//
//    // ============ Appium Setup ==============
//    static {
//        UiAutomator2Options options = new UiAutomator2Options();
//        options.setPlatformName("Android");
//        options.setDeviceName("Redmi Note 8 pro");
//        options.setPlatformVersion("11");
//        options.setAutomationName("UiAutomator2");
//        options.setCapability("ignoreHiddenApiPolicyError", true);
//        options.setCapability("newCommandTimeout", 300);
//        options.setCapability("uiautomator2ServerInstallTimeout", 60000);
//        options.setCapability("uiautomator2ServerLaunchTimeout", 60000);
//
//        try {
//            driver = new AndroidDriver(
//                    URI.create("http://127.0.0.1:4723/").toURL(),
//                    options
//            );
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//
//        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//    }
//
//    // ============ Launch Installed App ============
//    void launchApp(String packageName) {
//        driver.activateApp(packageName);
//    }
//
//    // ============ Sign Up ============
//    public static void singUp() throws InterruptedException {
//
//        Phounguabpay activeuab = new Phounguabpay();
//        activeuab.launchApp("com.uab.uabbankpay");
//
//        Thread.sleep(4000);
//
//        By signUpText =
//                By.xpath("//android.widget.TextView[@text=\"Don't have uabpay yet, Please Sign Up\"]");
//
//        wait.until(ExpectedConditions.elementToBeClickable(signUpText)).click();
//
//        Thread.sleep(500);
//        driver.findElement(By.xpath("//android.widget.EditText[@text=\"Full Name\"]"))
//                .sendKeys("HHH Testing");
//
//        driver.findElement(By.xpath("//android.widget.EditText[@text=\"Enter Phone Number\"]"))
//                .sendKeys("09975446233");
//
//        driver.findElement(By.xpath(
//                        "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[1]/android.view.ViewGroup/android.widget.ImageView"))
//                .click();
//
//        Thread.sleep(500);
//
//        driver.findElement(By.xpath(
//                        "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[2]"))
//                .click();
//
//        Thread.sleep(2000);
//
//        driver.findElement(By.xpath("//android.widget.EditText[@text=\"Verification Code\"]"))
//                .click();
//
//        Thread.sleep(400);
//
//        driver.findElement(By.id("android:id/text1")).click();
//    }
//
//    // ============ Go Home and Reopen ============
//    static void goHomeAndOpenUabPay() {
//        driver.pressKey(new KeyEvent(AndroidKey.HOME));
//        driver.activateApp("com.uab.uabbankpay");
//    }
//    public static void personalInformation() throws InterruptedException {
//
//        // tap on calendar icon
//        System.out.println("This page is after filling Singup form reach on Personal Information page");
//
//        driver.findElement(By.xpath(
//                "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup/android.widget.ImageView\n"
//        )).click();
//
//        System.out.println("after tap on DOD");
//
//        // tap on date
//        Thread.sleep(300);
//        driver.findElement(
//                AppiumBy.xpath("//*[normalize-space(@content-desc)='10 January 1990']")
//        ).click();
//
//        System.out.println("choosen date of birth");
//
//        // tap on ok btn on calendar
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//        String xpath =
//                "//android.widget.ScrollView[@resource-id='android:id/buttonPanel']" +
//                        "//android.widget.Button[2]";
//
//        WebElement btn = wait.until(
//                ExpectedConditions.elementToBeClickable(AppiumBy.xpath(xpath))
//        );
//        assert btn != null;
//        btn.click();
//
//        Thread.sleep(500);
//
//        // select gender
//        driver.findElement(By.xpath("//android.widget.TextView[@text=\"Female\"]")).click();
//
//        // tap on myanmar
//        driver.findElement(By.xpath("//android.widget.TextView[@text=\"Myanmar\"]")).click();
//
//        // choose drop down from NRC
//        driver.findElement(By.xpath("//android.widget.TextView[@text=\"1\"]")).click();
//        System.out.println("Tap on NRC ");
//
//        Thread.sleep(1000);
//        driver.findElement(By.xpath("//android.widget.TextView[@text=\"8\"]")).click();
//
//        Thread.sleep(1500);
//        driver.findElement(By.xpath("//android.widget.EditText[@text=\"NRC Number\"]"))
//                .sendKeys("112372");
//
//        // using scroll up
//        Phounguabpay sc = new Phounguabpay();
//        sc.scrollUp();
//
//        Thread.sleep(2000);
//
//        // fill father name
//        driver.findElement(By.xpath("//android.widget.EditText[@text=\"Father's Name\"]"))
//                .sendKeys("U San San");
//
//        // Permanent Address
//        Phounguabpay address1 = new Phounguabpay();
//        address1.addressFields();
//
//        Thread.sleep(1000);
//    }
//
//    public void scrollUp() {
//        driver.findElement(
//                AppiumBy.androidUIAutomator(
//                        "new UiScrollable(new UiSelector().scrollable(true))" +
//                                ".scrollIntoView(new UiSelector().text(\"Write full address here\"))"
//                )
//        );
//    }
//
//    public void scrollUptoEmail() {
//        driver.findElement(
//                AppiumBy.androidUIAutomator(
//                        "new UiScrollable(new UiSelector().scrollable(true))" +
//                                ".scrollIntoView(new UiSelector().text(\"Email\"))"
//                )
//        );
//    }
//
//    public void addressFields() throws InterruptedException {
//
//        // Countery- Myanmar
//        Thread.sleep(1000);
//
//        // Division
//        driver.findElement(By.xpath("//android.widget.TextView[@text=\"Select Division\"]")).click();
//        Thread.sleep(300);
//        driver.findElement(By.xpath("//android.widget.TextView[@text=\"BAGO\"]")).click();
//
//        // address
//        Thread.sleep(500);
//        System.out.println("Ready to enter Address fields");
//
//        driver.findElement(By.xpath("//android.widget.EditText[@text=\"Write full address here\"]"))
//                .sendKeys("No(14, ThudataNa street 3, Thingangyun Tsp, yangon");
//
//        // scroll up
//        Phounguabpay sc = new Phounguabpay();
//        sc.scrollUp();
//
//        Thread.sleep(2000);
//
//        // Tap on checkbox same as permanent address
//        driver.findElement(By.xpath("//android.widget.TextView[@text=\"Same as permanent address\"]"))
//                .click();
//
//        Thread.sleep(200);
//
//        // Scroll up to email
//        System.out.println("Scroll up to Email");
//        Phounguabpay sce = new Phounguabpay();
//        sce.scrollUptoEmail();
//
//        Thread.sleep(500);
//    }
//
////    public static void login() throws InterruptedException {
////        driver.findElement(By.xpath("//android.widget.EditText[@text=\"09\"]")).sendKeys("09975446233");
////
////        WebElement loginBtn = driver.findElement(
////                By.xpath("//android.widget.TextView[@text=\"LOG IN\"]"));
////        loginBtn.click();
////        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
////
////        WebElement otpField = wait.until(
////                ExpectedConditions.presenceOfElementLocated(
////                        By.xpath("//android.widget.EditText[contains(@text,'Verification')]")));
////
////                otpField.click();
////                goHomeAndOpenUabPay();
////                driver.findElement(By.id("android:id/content")).click();
////                System.out.println("OTP auto fill successful");
////
////
////        }
//
////    public static void login() {
////        try {
////            driver.findElement(
////                    By.xpath("//android.widget.EditText[@text=\"09\"]")
////            ).sendKeys("09975446233");
////
////            WebElement loginBtn = driver.findElement(
////                    By.xpath("//android.widget.TextView[@text=\"LOG IN\"]")
////            );
////            loginBtn.click();
////
//////            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//////
//////            WebElement otpField = wait.until(
//////                    ExpectedConditions.presenceOfElementLocated(
//////                            By.xpath("//android.widget.EditText[contains(@text,'Verification')]")
//////                    )
//////            );
//////
//////            otpField.click();
////            By otpLocator = By.xpath("//android.widget.EditText[contains(@text,'Verification')]");
////
////// First check if element exists
////            if (!driver.findElements(otpLocator).isEmpty()) {
////                // OTP exists → now use WebDriverWait
////                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
////                WebElement otpField = wait.until(
////                        ExpectedConditions.presenceOfElementLocated(otpLocator)
////                );
////
////                otpField.click();
////                System.out.println("OTP clicked successfully");
////                goHomeAndOpenUabPay();
////                driver.findElement(By.id("android:id/content")).click();
////
////                System.out.println("OTP auto fill successful");
////
////            } else {
////                // OTP does NOT exist → skip
////                System.out.println("OTP screen not found → skipping OTP step");
////            }
////
////
////
////        } catch (TimeoutException e) {
////            System.out.println("OTP field not found within time: " + e.getMessage());
////
////        } catch (NoSuchElementException e) {
////            System.out.println("Element not found: " + e.getMessage());
////
////        } catch (Exception e) {
////            System.out.println("Unexpected error during login: " + e.getMessage());
////        }
////    }
//////
////
////
////    public static void loginNRCpage() throws InterruptedException {
////        Thread.sleep(1000);
////
////        By nrcLocator = By.xpath("(//android.widget.ImageView)[3]"); // existing XPath
////
////        // Check if NRC element exists before clicking
////        if (!driver.findElements(nrcLocator).isEmpty()) {
////            driver.findElement(nrcLocator).click();
////            System.out.println("NRC element clicked");
////
////            // Scroll to MAKANA and click
////            driver.findElement(AppiumBy.androidUIAutomator(
////                    "new UiScrollable(new UiSelector().scrollable(true))" +
////                            ".scrollIntoView(new UiSelector().text(\"MAKANA\"))"
////            )).click();
////
////            // Fill NRC number
////            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
////            By nrcFieldLocator = By.xpath("//android.widget.EditText[contains(@text,'Please enter NRC Number')]");
////            if (!driver.findElements(nrcFieldLocator).isEmpty()) {
////                WebElement nrcField = wait.until(
////                        ExpectedConditions.presenceOfElementLocated(nrcFieldLocator)
////                );
////                nrcField.sendKeys("175533");
////                System.out.println("NRC fill successful");
////            } else {
////                System.out.println("NRC field not found → skipping fill");
////            }
////
////            // Click CONFIRM if exists
////            By confirmBtnLocator = By.xpath("//android.widget.TextView[@text=\"CONFIRM\"]");
////            if (!driver.findElements(confirmBtnLocator).isEmpty()) {
////                driver.findElement(confirmBtnLocator).click();
////            }
////
////            Thread.sleep(1500);
////
////            // Click EditText before passcode
////            By editTextLocator = By.xpath("//android.widget.EditText");
////            if (!driver.findElements(editTextLocator).isEmpty()) {
////                driver.findElement(editTextLocator).click();
////                Thread.sleep(100);
////            }
////
////            // Enter passcode
////            passcode();
////            System.out.println("Passcode fill successful");
////
////            Thread.sleep(1000);
////            System.out.println("Reach Home page of uatpay application");
////
////            // Click button2 if exists
////            By button2Locator = By.xpath("android:id/button2");
////            if (!driver.findElements(button2Locator).isEmpty()) {
////                driver.findElement(button2Locator).click();
////            }
////
////            Thread.sleep(4000);
////
////            System.out.println("Tap on my profile");
////            By profileLocator = By.xpath("//android.widget.ImageView");
////            if (!driver.findElements(profileLocator).isEmpty()) {
////                driver.findElement(profileLocator).click();
////            }
////
////            // Logout
////            By logoutLocator = By.xpath("//android.widget.TextView[@text=\"LOGOUT\"]");
////            if (!driver.findElements(logoutLocator).isEmpty()) {
////                driver.findElement(logoutLocator).click();
////                System.out.println("Logout successfully");
////            }
////
////        } else {
////            System.out.println("NRC element not found → skipping NRC page actions");
////        }
////    }
////
////    // Passcode method unchanged
////    public static void passcode() {
////        String[] sequence = {"1", "2"};
////
////        for (int i = 0; i < 3; i++) {
////            for (String s : sequence) {
////                driver.findElement(
////                        By.xpath("//android.widget.TextView[@text='" + s + "']")
////                ).click();
////            }
////        }
////    }
//
//
//
////----------------------------------
//
//public static void login() {
//
//    try {
//        // Enter phone number
//        driver.findElement(
//                By.xpath("//android.widget.EditText[@text=\"09\"]")
//        ).sendKeys("09975446233");
//
//        // Click LOGIN
//        driver.findElement(
//                By.xpath("//android.widget.TextView[@text=\"LOG IN\"]")
//        ).click();
//
//        // OTP locator
//        By otpLocator = By.xpath("//android.widget.EditText[contains(@text,'Verification')]");
//
//        // Check OTP existence
//        if (!driver.findElements(otpLocator).isEmpty()) {
//
//            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//            WebElement otpField = wait.until(
//                    ExpectedConditions.presenceOfElementLocated(otpLocator)
//            );
//
//            otpField.click();
//            System.out.println("OTP clicked successfully");
//
//            goHomeAndOpenUabPay();
//            driver.findElement(By.id("android:id/content")).click();
//
//            System.out.println("OTP auto fill successful");
//
//        } else {
//            System.out.println("OTP screen not found → skipping OTP step");
//        }
//
//    } catch (Exception e) {
//        System.out.println("Login flow error: " + e.getMessage());
//    }
//}
//
//    public static void loginNRCpage() throws InterruptedException {
//
//        Thread.sleep(1000);
//
//        By nrcLocator = By.xpath("(//android.widget.ImageView)[3]");
//
//        if (driver.findElements(nrcLocator).isEmpty()) {
//            System.out.println("NRC element not found → skipping NRC page actions");
//            return;
//        }
//
//        // Click NRC dropdown
//        driver.findElement(nrcLocator).click();
//        System.out.println("NRC element clicked");
//
//        // Scroll and select MAKANA
//        driver.findElement(AppiumBy.androidUIAutomator(
//                "new UiScrollable(new UiSelector().scrollable(true))" +
//                        ".scrollIntoView(new UiSelector().text(\"MAKANA\"))"
//        )).click();
//
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//        // NRC input field
//        By nrcFieldLocator = By.xpath("//android.widget.EditText[contains(@text,'Please enter NRC Number')]");
//        if (!driver.findElements(nrcFieldLocator).isEmpty()) {
//            wait.until(
//                    ExpectedConditions.presenceOfElementLocated(nrcFieldLocator)
//            ).sendKeys("175533");
//            System.out.println("NRC fill successful");
//        }
//
//        // CONFIRM button
//        By confirmBtnLocator = By.xpath("//android.widget.TextView[@text=\"CONFIRM\"]");
//        if (!driver.findElements(confirmBtnLocator).isEmpty()) {
//            driver.findElement(confirmBtnLocator).click();
//        }
//
//        Thread.sleep(1500);
//
//        // Focus EditText before passcode
//        By editTextLocator = By.xpath("//android.widget.EditText");
//        if (!driver.findElements(editTextLocator).isEmpty()) {
//            driver.findElement(editTextLocator).click();
//            Thread.sleep(100);
//        }
//
//        // Enter passcode
//        passcode();
//        System.out.println("Passcode fill successful");
//
//        Thread.sleep(1000);
//        System.out.println("Reach Home page of uatpay application");
//
//        // Click button2
//        By button2Locator = By.xpath("android:id/button2");
//        if (!driver.findElements(button2Locator).isEmpty()) {
//            driver.findElement(button2Locator).click();
//        }
//
//        Thread.sleep(4000);
//
//        // Profile & logout
//        By profileLocator = By.xpath("//android.widget.ImageView");
//        if (!driver.findElements(profileLocator).isEmpty()) {
//            driver.findElement(profileLocator).click();
//        }
//
//        By logoutLocator = By.xpath("//android.widget.TextView[@text=\"LOGOUT\"]");
//        if (!driver.findElements(logoutLocator).isEmpty()) {
//            driver.findElement(logoutLocator).click();
//            System.out.println("Logout successfully");
//        }
//    }
//
//    private static void passcode() {
//    }
//
//
//    // ============ Continue Personal Info ============
//    public static void transfer()throws InterruptedException{
//
//        driver.findElement(By.xpath(
//                "//android.widget.TextView[@text=\"Transfer\"]")).click();
//        Thread.sleep(2000);
//        System.out.println("Tap on Transfer module");
//        // Transfer To
//        driver.findElement(By.xpath("(//android.widget.TextView[@text=\"Select Account\"])")).click();
//        Thread.sleep(2000);
//        System.out.println("Tap on Select account arrow");
//        String accountXpath1 = "//android.widget.TextView[@text=\"Phoung Phoung\"]";
//        driver.findElement(By.xpath(accountXpath1)).click();
//        System.out.println("Transfer To Account Selected Successfully!");
//        Thread.sleep(2000);
//
//        //Amount
//        driver.findElement(By.xpath("//android.widget.EditText")).sendKeys("1000");
//        System.out.println("Enter Amount  Successfully!");
//        Thread.sleep(3000);
//
//        //Transfer from
//        driver.findElement(By.xpath(
//                "//android.widget.TextView[@text=\"Select Account\"]")).click();
//        Thread.sleep(2000);
//        System.out.println("Tap on Transfer From  dropdown");
//        String accountXpath = "//android.widget.TextView[@text=\"Savings Account 10010243458\"]";
//        driver.findElement(By.xpath(accountXpath)).click();
//        System.out.println("Transfer from Account Selected Successfully!");
//        Thread.sleep(1000);
//
//        //Remark
//        driver.findElement(By.xpath("(//android.widget.EditText)[2]")).sendKeys("Testing");
//        System.out.println("Remark data ");
//        //Continue Btn
//        driver.findElement(By.xpath(
//                "//android.widget.TextView[@text=\"CONTINUE\"]")).click();
//        Thread.sleep(2000);
//        System.out.println("Tap on Continue button ");
//        //Confirm Btn
//        driver.findElement(By.xpath("//android.widget.TextView[@text=\"CONFIRM\"]")).click();
//        Thread.sleep(2000);
//        System.out.println("Tap on Confirm button");
//        //Passcode
//        String passcode = "121212";
//        for (char c : passcode.toCharArray()) {
//            driver.findElement(By.xpath("//*[@text='" + c + "']")).click();
//            Thread.sleep(100);
//        }
//        Thread.sleep(1500);
//
//        //Btn Home
//        driver.findElement(By.xpath(
//                "//android.widget.TextView[@text=\"BACK TO HOME\"]")).click();
//    }
//
//    public static void topUp() throws InterruptedException{
//
//        driver.findElement(By.xpath("//android.widget.TextView[@text=\"Topup\"]")).click();
//        Thread.sleep(400);
//
//        driver.findElement(By.xpath("//android.widget.EditText[@text=\"09975446233\"]")).sendKeys("09964233241");
//        Thread.sleep(300);
//
//        driver.findElement(By.xpath("//android.widget.TextView[@text=\"1000\"]")).click();
//        Thread.sleep(300);
//
//        driver.findElement(By.xpath("//android.widget.TextView[@text=\"CONTINUE\"]")).click();
//        Thread.sleep(300);
//
//        driver.findElement(By.xpath("//android.widget.TextView[@text=\"SUBMIT\"]")).click();
//        Thread.sleep(500);
//
//            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//            WebElement doneBtn = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            By.xpath("//android.widget.TextView[@text=\"DONE\"]")
//                    )
//            );
//            doneBtn.click();
//            System.out.println("DONE button clicked");
//        }
//
//    // ============ MAIN ============
//    public static void main(String[] args) throws InterruptedException {
//
//        // singUp();
//        //personalInformation();
//        login();
//        loginNRCpage();
//        //transfer();
//        //topUp();
//
//
//        if (driver != null) {
//            driver.quit();
//        }
//    }
//}

//
//import io.appium.java_client.AppiumBy;
//import io.appium.java_client.android.AndroidDriver;
//import io.appium.java_client.android.nativekey.AndroidKey;
//import io.appium.java_client.android.nativekey.KeyEvent;
//import io.appium.java_client.android.options.UiAutomator2Options;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//import java.net.URI;
//import java.time.Duration;
//
//public class Phounguabpay {
//
//    private static final Logger log = LoggerFactory.getLogger(Phounguabpay.class);
//    static AndroidDriver driver;
//    static WebDriverWait wait;
//
//    // ================= Appium Setup =================
//    static {
//        UiAutomator2Options options = new UiAutomator2Options();
//        options.setPlatformName("Android");
//        options.setDeviceName("Redmi Note 8 pro");
//        options.setPlatformVersion("11");
//        options.setAutomationName("UiAutomator2");
//        options.setCapability("ignoreHiddenApiPolicyError", true);
//        options.setCapability("newCommandTimeout", 300);
//        options.setCapability("uiautomator2ServerInstallTimeout", 60000);
//        options.setCapability("uiautomator2ServerLaunchTimeout", 60000);
//
//        try {
//            driver = new AndroidDriver(
//                    URI.create("http://127.0.0.1:4723/").toURL(),
//                    options
//            );
//        } catch (Exception e) {
//            throw new RuntimeException("Driver initialization failed", e);
//        }
//
//        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//    }
//
//    // ================= Utility =================
//    void launchApp(String packageName) {
//        driver.activateApp(packageName);
//    }
//
//    static void goHomeAndOpenUabPay() {
//        driver.pressKey(new KeyEvent(AndroidKey.HOME));
//        driver.activateApp("com.uab.uabbankpay");
//    }
//
//    // ================= Sign Up =================
//    public static void singUp() throws InterruptedException {
//
//        new Phounguabpay().launchApp("com.uab.uabbankpay");
//        Thread.sleep(4000);
//
//        By signUpText = By.xpath("//android.widget.TextView[@text=\"Don't have uabpay yet, Please Sign Up\"]");
//        wait.until(ExpectedConditions.elementToBeClickable(signUpText)).click();
//
//        Thread.sleep(500);
//        driver.findElement(By.xpath("//android.widget.EditText[@text=\"Full Name\"]"))
//                .sendKeys("HHH Testing");
//
//        driver.findElement(By.xpath("//android.widget.EditText[@text=\"Enter Phone Number\"]"))
//                .sendKeys("09975446233");
//
//        driver.findElement(By.xpath(
//                        "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[1]/android.view.ViewGroup/android.widget.ImageView"))
//                .click();
//
//        Thread.sleep(500);
//        driver.findElement(By.xpath(
//                        "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[2]"))
//                .click();
//
//        Thread.sleep(2000);
//        driver.findElement(By.xpath("//android.widget.EditText[@text=\"Verification Code\"]")).click();
//        Thread.sleep(400);
//        driver.findElement(By.id("android:id/text1")).click();
//    }
//
//    // ================= Personal Information =================
//    public static void personalInformation() throws InterruptedException {
//
//        driver.findElement(By.xpath(
//                        "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup/android.widget.ImageView"))
//                .click();
//
//        Thread.sleep(300);
//        driver.findElement(
//                        AppiumBy.xpath("//*[normalize-space(@content-desc)='10 January 1990']"))
//                .click();
//
//        By okBtn = AppiumBy.xpath(
//                "//android.widget.ScrollView[@resource-id='android:id/buttonPanel']//android.widget.Button[2]");
//        wait.until(ExpectedConditions.elementToBeClickable(okBtn)).click();
//
//        Thread.sleep(500);
//        driver.findElement(By.xpath("//android.widget.TextView[@text=\"Female\"]")).click();
//        driver.findElement(By.xpath("//android.widget.TextView[@text=\"Myanmar\"]")).click();
//
//        driver.findElement(By.xpath("//android.widget.TextView[@text=\"1\"]")).click();
//        Thread.sleep(1000);
//        driver.findElement(By.xpath("//android.widget.TextView[@text=\"8\"]")).click();
//
//        Thread.sleep(1500);
//        driver.findElement(By.xpath("//android.widget.EditText[@text=\"NRC Number\"]"))
//                .sendKeys("112372");
//
//        scrollUp();
//
//        Thread.sleep(2000);
//        driver.findElement(By.xpath("//android.widget.EditText[@text=\"Father's Name\"]"))
//                .sendKeys("U San San");
//
//        addressFields();
//    }
//
//    // ================= Scroll Helpers =================
//    static void scrollUp() {
//        driver.findElement(AppiumBy.androidUIAutomator(
//                "new UiScrollable(new UiSelector().scrollable(true))" +
//                        ".scrollIntoView(new UiSelector().text(\"Write full address here\"))"));
//    }
//
//    static void scrollUptoEmail() {
//        driver.findElement(AppiumBy.androidUIAutomator(
//                "new UiScrollable(new UiSelector().scrollable(true))" +
//                        ".scrollIntoView(new UiSelector().text(\"Email\"))"));
//    }
//
//    // ================= Address =================
//    static void addressFields() throws InterruptedException {
//
//        driver.findElement(By.xpath("//android.widget.TextView[@text=\"Select Division\"]")).click();
//        Thread.sleep(300);
//        driver.findElement(By.xpath("//android.widget.TextView[@text=\"BAGO\"]")).click();
//
//        Thread.sleep(500);
//        driver.findElement(By.xpath("//android.widget.EditText[@text=\"Write full address here\"]"))
//                .sendKeys("No(14, ThudataNa street 3, Thingangyun Tsp, yangon");
//
//        scrollUp();
//        Thread.sleep(2000);
//
//        driver.findElement(By.xpath("//android.widget.TextView[@text=\"Same as permanent address\"]"))
//                .click();
//
//        scrollUptoEmail();
//    }
//
//    // ================= Login =================
//    public static void login() {
//
//        try {
//            driver.findElement(By.xpath("//android.widget.EditText[@text=\"09\"]"))
//                    .sendKeys("09975446233");
//
//            driver.findElement(By.xpath("//android.widget.TextView[@text=\"LOG IN\"]"))
//                    .click();
//
//            By otpLocator = By.xpath("//android.widget.EditText[contains(@text,'Verification')]");
//
//            if (driver.findElements(otpLocator).isEmpty()) {
//
//                wait.until(ExpectedConditions.presenceOfElementLocated(otpLocator)).click();
//                goHomeAndOpenUabPay();
//                Thread.sleep(500);
//                driver.findElement(By.id("android:id/content")).click();
//                log.info("OTP auto fill successful");
//            } else {
//                passcode();
//                log.info("OTP screen not found → skipped");
//                log.info("Enter passcode");
//            }
//
//        } catch (Exception e) {
//            log.error("Login flow error", e);
//        }
//    }
//
//    // ================= NRC Page =================
//    public static void loginNRCpage() throws InterruptedException {
//
//        Thread.sleep(1000);
//        By nrcLocator = By.xpath("(//android.widget.ImageView)[3]");
//
//        if (driver.findElements(nrcLocator).isEmpty()) return;
//
//        driver.findElement(nrcLocator).click();
//        System.out.println("Tap on NRC field 1,2.3 drop down");
//        System.out.println("----");
//        WebElement element = driver.findElement(By.xpath("//android.widget.ImageView)[8]"));
//        element.click();
//
//        driver.findElement(AppiumBy.androidUIAutomator(
//                "new UiScrollable(new UiSelector().scrollable(true))" +
//                        ".scrollIntoView(new UiSelector().text(\"MAKANA\"))")).click();
//
//        By nrcField = By.xpath("//android.widget.EditText[contains(@text,'Please enter NRC Number')]");
//        if (!driver.findElements(nrcField).isEmpty()) {
//            wait.until(ExpectedConditions.presenceOfElementLocated(nrcField))
//                    .sendKeys("175533");
//        }
//
//        By confirmBtn = By.xpath("//android.widget.TextView[@text=\"CONFIRM\"]");
//        if (!driver.findElements(confirmBtn).isEmpty()) {
//            driver.findElement(confirmBtn).click();
//        }
//
//        Thread.sleep(1500);
//        passcode();
//    }
//
//    private static void passcode() {
//        String passcode = "121212";
//        for (char c : passcode.toCharArray()) {
//            driver.findElement(By.xpath("//*[@text='" + c + "']")).click();
//        }
//    }
//
//    // ================= MAIN =================
//    public static void main(String[] args) throws InterruptedException {
//
//        login();
//        loginNRCpage();
//        singUp();
//        personalInformation();
//        //transfer();
//        //topUp();
//
//        if (driver != null) {
//            driver.quit();
//        }
//    }
//}

package Phounguabpay;

import org.openqa.selenium.WebElement;
import uabpay.base.BaseTest;
import uabpay.pages.*;
import org.testng.annotations.Test;

public class Phounguabpay extends BaseTest {

        @Test
        public void testUabLogin() throws InterruptedException {
            LoginPage loginPage = new LoginPage(driver);
            //loginPage.loginProcess("09975446233");
            loginPage.loginwithpasscode();
            enterpasscode();
        }
    //    @Test
    //    public void NRCpage() throws InterruptedException {
    //        NRCpage nrcPage = new NRCpage(driver);
    //        nrcPage.loginNRCpage("175533");
    //    }

        @Test
        public void enterpasscode(){
            NRCpage nrCpage = new NRCpage(driver);
            nrCpage.enterpasscode("121212");

        }

        @Test
        public void transferTest() throws Exception {

            Transfer transfer = new Transfer(driver);
            transfer.doTransfer();
            enterpasscode();
            Thread.sleep(2000);
            transfer.backtoHome();


        }

        @Test
        public void topupmodule() throws InterruptedException {
            Topup topup = new Topup(driver);
            topup.doTopup();
        }
        @Test
        public void CashInmodule() throws InterruptedException {
            CashIn cashinn = new CashIn(driver);
            cashinn.doCashIn();
            enterpasscode();

        }
        @Test
        public void doaccount() throws InterruptedException {
            Account account = new Account(driver);
            account.doaccount();
        }

        @Test
        public void bankacc() throws InterruptedException {
            BankService bankService = new BankService(driver);
            bankService.dobankservice();
            Thread.sleep(1000);

        }
        @Test
        public void CashinBank() throws InterruptedException {
        CashinBank bank= new CashinBank(driver);
        bank.doCashinBank();


        }

        @Test
        public void quickLogin() throws InterruptedException {
        QuickLogin quickLogin= new QuickLogin(driver);
        quickLogin.loginProcess();
        }

        @Test
        public void cashinMPUCard() throws InterruptedException {
        CashInMPUCard mpucard = new CashInMPUCard(driver);
        mpucard.docashinMPUCard();
        }

        @Test
        public void cashinVISA(){
            CashInVisa cvisa = new CashInVisa(driver);
            cvisa.docashinVISA();

        }
        @Test
        public void CashinMaster() throws InterruptedException {
        CashinMaster master= new CashinMaster(driver);
        master.CashinMaster();
        }
        @Test
        public void CashinUnion() throws InterruptedException {
        CashinUnion union = new CashinUnion(driver);
        union.CashinUnion();
        }



}

