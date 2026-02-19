package pratice;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.AndroidDriver;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class LaunchApp {

	public static void main(String[] args) throws Throwable   {
		
		DesiredCapabilities dc = new DesiredCapabilities();
		dc.setCapability("platformName", "android");
		dc.setCapability("automationName", "uiautomator2");
		dc.setCapability("appium:deviceName", "Galaxy S20 Ultra LTE");
		dc.setCapability("appium:udid", "R5CN303BF1N");
		dc.setCapability("unlockType", "pattern");
		dc.setCapability("unlockKey", "7586");
		dc.setCapability("appPackage", "com.samsung.android.dialer");
		dc.setCapability("appActivity", "com.samsung.android.dialer.DialtactsActivity");
		
		URL url = new URL("http://127.0.0.1:4723");

		AndroidDriver driver = new AndroidDriver(url, dc);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(AppiumBy.id("android:id/button1")).click();
		driver.findElement(AppiumBy.id("com.samsung.android.dialer:id/nine")).click();
		driver.findElement(AppiumBy.id("com.samsung.android.dialer:id/eight")).click();
		driver.findElement(AppiumBy.id("com.samsung.android.dialer:id/four")).click();
		driver.findElement(AppiumBy.id("com.samsung.android.dialer:id/four")).click();
		driver.findElement(AppiumBy.id("com.samsung.android.dialer:id/seven")).click();
		driver.findElement(AppiumBy.id("com.samsung.android.dialer:id/zero")).click();
		driver.findElement(AppiumBy.id("com.samsung.android.dialer:id/zero")).click();
		driver.findElement(AppiumBy.id("com.samsung.android.dialer:id/zero")).click();
		driver.findElement(AppiumBy.id("com.samsung.android.dialer:id/two")).click();
		driver.findElement(AppiumBy.id("com.samsung.android.dialer:id/two")).click();
		driver.findElement(AppiumBy.accessibilityId("Call")).click();
		Thread.sleep(10000);
		driver.findElement(AppiumBy.accessibilityId("End call")).click();
		driver.findElement(AppiumBy.xpath("//android.widget.TextView[@content-desc=\"Recents, Selected\"]")).click();
		driver.pressKey(new KeyEvent(AndroidKey.HOME));

	}

}
