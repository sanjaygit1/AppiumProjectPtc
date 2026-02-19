package pratice;

import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class EmulatorPin {
    public static void main(String[] args) throws Throwable {
        
        // Set Desired Capabilities
        DesiredCapabilities dc = new DesiredCapabilities();
        dc.setCapability("platformName", "Android");
        dc.setCapability("automationName", "UiAutomator2");
        dc.setCapability("deviceName", "emulator-5554");   // match adb devices output
        dc.setCapability("udid", "emulator-5554");
        dc.setCapability("appPackage", "com.android.settings");   
        dc.setCapability("appActivity", "com.android.settings.Settings");
        dc.setCapability("noReset", true);

        // Start Appium driver
        URL url = new URL("http://127.0.0.1:4723/");
        AppiumDriver driver = new AppiumDriver(url, dc);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Step 1: Click on search bar
        WebElement searchBar = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.id("com.android.settings:id/search_action_bar")));
        searchBar.click();
        System.out.println("Clicked search bar");

        // Step 2: Wait for search text box and enter "pin"
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("android:id/search_src_text")));
        searchBox.sendKeys("pin");
        System.out.println("Typed 'pin' in search box");

        // Step 3: Wait for search result and click
        WebElement ele1 = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.support.v7.widget.RecyclerView[@resource-id=\"com.google.android.settings.intelligence:id/list_results\"]/android.widget.LinearLayout[4]/android.widget.LinearLayout")));
        ele1.click();
        System.out.println("Clicked 4th search result");

        // Step 4: Click on option inside results
        WebElement ele2 = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//androidx.recyclerview.widget.RecyclerView[@resource-id=\"com.android.permissioncontroller:id/recycler_view\"]/android.widget.LinearLayout[2]/android.widget.RelativeLayout")));
        ele2.click();
        System.out.println("Clicked 2nd option in list");

        // Step 5: Click on PIN option
        WebElement ele3 = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.widget.LinearLayout[@resource-id=\"com.android.settings:id/lock_pin\"]/android.widget.RelativeLayout")));
        ele3.click();
        System.out.println("Clicked Lock by PIN option");

        // Done
        System.out.println("Test completed successfully ✅");
        
        driver.quit();
    }
}
