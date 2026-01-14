//package uabpay.utils;
//
//import io.appium.java_client.AppiumBy;
//import io.appium.java_client.android.AndroidDriver;
//import io.appium.java_client.android.nativekey.AndroidKey;
//import io.appium.java_client.android.nativekey.KeyEvent;
//import org.openqa.selenium.By;
//
//public class AppUtils {
//    private AndroidDriver driver;
//
//    public AppUtils(AndroidDriver driver) {
//        this.driver = driver;
//    }
//
//    public void goHomeAndOpenUabPay() {
//        driver.pressKey(new KeyEvent(AndroidKey.HOME));
//        driver.activateApp("com.uab.uabbankpay");
//    }
//    public void scrollUpto8() {
//        driver.findElement(AppiumBy.androidUIAutomator(
//                "new UiScrollable(new UiSelector().scrollable(true))" +
//                        ".scrollIntoView(new UiSelector().text(\"8\"))"));
//    }
//    public void scrollUp() {
//        driver.findElement(AppiumBy.androidUIAutomator(
//                "new UiScrollable(new UiSelector().scrollable(true))" +
//                        ".scrollIntoView(new UiSelector().text(\"Write full address here\"))"));
//    }
//
//    public void scrollUptoEmail() {
//        driver.findElement(AppiumBy.androidUIAutomator(
//                "new UiScrollable(new UiSelector().scrollable(true))" +
//                        ".scrollIntoView(new UiSelector().text(\"Email\"))"));
//    }
//
//    // This handles the typing logic
//    public void enterPasscode(String pin) {
//        for (char c : pin.toCharArray()) {
//            driver.findElement(By.xpath("//android.widget.TextView[@text='" + c + "']")).click();
//        }
//    }
//
//    // This is your shortcut for the default pin
//    public void enterDefaultPasscode() {
//        enterPasscode("121212");
//    }
//
//
//
//    public void scrollUptomakana() {
//        driver.findElement(AppiumBy.androidUIAutomator(
//                "new UiScrollable(new UiSelector().scrollable(true))" +
//                        ".scrollIntoView(new UiSelector().text(\"MAKANA\"))"));
//    }}


package uabpay.utils;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.Collections;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AppUtils {

    private AndroidDriver driver;

    public AppUtils(AndroidDriver driver) {
        this.driver = driver;
    }

    // Navigate to home and open uabpay app
    public void goHomeAndOpenUabPay() {
        driver.pressKey(new KeyEvent(AndroidKey.HOME));
        driver.activateApp("com.uab.uabbankpay");
    }


    // Generic scroll to any text
    public void scrollToText(String text) {
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().text(\"" + text + "\"))"));
    }

    public void swipeUpFromElement(AndroidDriver driver, By drawerHandle) {

    WebElement element = driver.findElement(drawerHandle);
    Point location = element.getLocation();
    Dimension size = element.getSize();

    int startX = location.getX() + size.getWidth() / 2;
    int startY = location.getY() + size.getHeight() / 2;

    Dimension screen = driver.manage().window().getSize();
    int endY = (int) (screen.height * 0.2);

    PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
    Sequence swipe = new Sequence(finger, 1);

    swipe.addAction(finger.createPointerMove(Duration.ZERO,
            PointerInput.Origin.viewport(), startX, startY));
    swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
    swipe.addAction(finger.createPointerMove(Duration.ofMillis(700),
            PointerInput.Origin.viewport(), startX, endY));
    swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

    driver.perform(Collections.singletonList(swipe));
    }

    public  void swipeUpOne(AndroidDriver driver) {
        Dimension size = driver.manage().window().getSize();
        int startX = size.width / 2;
        int startY = (int) (size.height * 0.75);
        int endY   = (int) (size.height * 0.25);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO,
                PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(800),
                PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }


    // Scroll helpers (examples)
    public void pressEnterKey() {
        driver.pressKey(new KeyEvent(AndroidKey.ENTER));
    }


    public void scrollUp() {
        scrollToText("Write full address here");
    }

    public void scrollUpToBankservice(){
        scrollToText("Money Transfer");
    }



    public void scrollUpto8(){
        scrollToText("8");
    }

    public void scrollUptoEmail() {
        scrollToText("Email");
    }

    public void scrollUptomakana() {
        scrollToText("MAKANA");
    }

    // Enter passcode – default is 121212
    public void enterDefaultPasscode() {
        enterPasscode("121212");
    }



    // Enter any custom passcode
    public void enterPasscode(String pin) {
        for (char c : pin.toCharArray()) {
            driver.findElement(By.xpath("//android.widget.TextView[@text='" + c + "']")).click();
            try { Thread.sleep(100); } catch (InterruptedException ignored) {}
        }
    }

    //OTP
    public String getOTPFromNotification() throws InterruptedException {
        driver.openNotifications();
        Thread.sleep(3000);

        try {
            java.util.List<WebElement> allTextViews = driver.findElements(AppiumBy.className("android.widget.TextView"));
            for (WebElement view : allTextViews) {
                String text = view.getText();
                Pattern pattern = Pattern.compile("(?<!\\d)\\d{6}(?!\\d)");
                Matcher matcher = pattern.matcher(text);

                if (matcher.find()) {
                    String otp = matcher.group();
                    System.out.println("OTP find " + otp);

                    driver.navigate().back();
                    return otp;
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        driver.navigate().back();
        return null;
    }

    public void verifyOTP() throws InterruptedException {
        String otpCode = getOTPFromNotification();
        if (otpCode != null) {
            WebElement otpInput = driver.findElement(AppiumBy.className("android.widget.EditText"));
            otpInput.clear();
            otpInput.sendKeys(otpCode);
        } else {
            throw new RuntimeException("OTP Not Found");
        }
    }
}

