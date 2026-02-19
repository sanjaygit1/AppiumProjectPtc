package pratice;

import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class Flipkart {
	public static void main(String[] args) throws Throwable   {
		
		DesiredCapabilities dc = new DesiredCapabilities();
		dc.setCapability("platformName", "android");
		dc.setCapability("automationName", "uiautomator2");
		dc.setCapability("appium:deviceName", "Galaxy S20 Ultra LTE");
		dc.setCapability("appium:udid", "R5CN303BF1N");
		dc.setCapability("unlockType", "pattern");
		dc.setCapability("unlockKey", "7586");

		dc.setCapability("appPackage", "com.flipkart.android");
		dc.setCapability("appActivity", "com.flipkart.android.activity.HomeFragmentHolderActivity");
		
		
		URL url = new URL("http://127.0.0.1:4723");
//		AppiumDriver driver = new AppiumDriver(url,dc);
		AndroidDriver driver = new AndroidDriver(url, dc);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement backBtn = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.id("com.flipkart.android:id/custom_back_icon")));
		backBtn.click();
		
		WebElement ele = driver.findElement(AppiumBy.xpath("//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup/android.view.ViewGroup[2]/android.widget.ImageView"));
//		WebDriverWait wait1= new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(ele)).click();
		driver.pressKey(new KeyEvent(AndroidKey.ENTER));
		
	}
}
