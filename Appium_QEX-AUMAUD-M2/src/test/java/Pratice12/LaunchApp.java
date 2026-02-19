package Pratice12;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.net.UrlChecker;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class LaunchApp {

	public static void main(String[] args) throws Throwable {
		
		DesiredCapabilities dc = new DesiredCapabilities();
		dc.setCapability("platformName", "android");
		dc.setCapability("automationName", "uiautomator2");
		dc.setCapability("appium:deviceName", "Galaxy S20 Ultra LTE");
		dc.setCapability("appium:udid", "R5CN303BF1N");
		dc.setCapability("unlockType", "pattern");
		dc.setCapability("unlockKey", "7586");
		
		dc.setCapability("appPackage", "com.samsung.android.dialer");
		dc.setCapability("appActivity", "com.samsung.android.dialer.DialtactsActivity");
		
//		dc.setCapability("appPackage", "com.sec.android.app.popupcalculator");
//		dc.setCapability("appActivity", "com.sec.android.app.popupcalculator.Calculator");
		
		
		URL url = new URL("http://127.0.0.1:4723");
		AppiumDriver driver = new AppiumDriver(url,dc);
		
		driver.findElement(AppiumBy.id("android:id/button1")).click();
		
		
		

	}

}
