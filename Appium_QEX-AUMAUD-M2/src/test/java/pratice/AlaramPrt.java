package pratice;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class AlaramPrt {

	public static void main(String[] args) throws Throwable {
		
		DesiredCapabilities dc=new DesiredCapabilities();
		dc.setCapability("platformName", "android");
		dc.setCapability("appium:automationName", "uiAutomator2");
		dc.setCapability("appium:deviceName", "Galaxy S20 Ultra LTE");
		dc.setCapability("appium:udid", "R5CN303BF1N");
		dc.setCapability("unlockType", "pattern");
		dc.setCapability("unlockKey", "7586");
		dc.setCapability("appPackage", "com.sec.android.app.clockpackage");   // remove space
		dc.setCapability("appActivity", "com.sec.android.app.clockpackage.ClockPackage");
		

		URL url = new URL("http://127.0.0.1:4723");
//		AppiumDriver driver = new AppiumDriver(url,dc);// Within the application.
		AndroidDriver driver = new AndroidDriver(url, dc);// AndroidDriver will help us to perform system related actions or operation.
		
		driver.findElement(AppiumBy.accessibilityId("Add alarm")).click();

	}

}
