package pratice;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class MultipleApp {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub

		DesiredCapabilities dc = new DesiredCapabilities();
		dc.setCapability("platformName", "android");
		dc.setCapability("automationName", "uiautomator2");
		dc.setCapability("appium:deviceName", "NIYAS MOHAMMED's S23 ULTRA");
		dc.setCapability("appium:udid", "R5CX534GH5X");
//		dc.setCapability("unlockType", "pin");
//		dc.setCapability("unlockKey", "071222");
		dc.setCapability("appPackage", "com.sec.android.app.launcher");   // remove space
		dc.setCapability("appActivity", "com.sec.android.app.launcher.activities.LauncherActivity");
//		dc.setCapability("noReset", true);

		
		URL url = new URL("http://127.0.0.1:4723");
	
		AndroidDriver driver = new AndroidDriver(url, dc);
		driver.findElement(AppiumBy.accessibilityId("Play Store")).click();
		driver.pressKey(new KeyEvent(AndroidKey.HOME));
		Thread.sleep(1000);
		
		driver.findElement(AppiumBy.accessibilityId("Camera")).click();
		driver.pressKey(new KeyEvent(AndroidKey.HOME));
		Thread.sleep(1000);
		
		driver.findElement(AppiumBy.accessibilityId("Messages")).click();
		driver.pressKey(new KeyEvent(AndroidKey.HOME));
		Thread.sleep(1000);
		
			
	}

}
