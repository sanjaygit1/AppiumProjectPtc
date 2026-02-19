package Pratice12;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class DailCallInEMulator {

	public static void main(String[] args) throws Throwable {
		
		DesiredCapabilities dc = new DesiredCapabilities();
		dc.setCapability("platformName", "android");
		dc.setCapability("automationName", "uiautomator2");
		dc.setCapability("appium:deviceName", "sdk_gphone64_x86_64");
		dc.setCapability("appium:udid", "emulator-5554");
//		dc.setCapability("unlockType", "pattern");
//		dc.setCapability("unlockKey", "7586");
		dc.setCapability("appPackage", "com.google.android.dialer");
		dc.setCapability("appActivity", "com.google.android.dialer.extensions.GoogleDialtactsActivity");
		
		URL url=new URL("http://127.0.0.1:4723");
		AndroidDriver driver=new AndroidDriver(url,dc);
		driver.findElement(AppiumBy.id("com.google.android.dialer:id/dialpad_fab")).click();
		driver.findElement(AppiumBy.id("com.google.android.dialer:id/nine")).click();
		driver.findElement(AppiumBy.id("com.google.android.dialer:id/three")).click();
		driver.findElement(AppiumBy.id("com.google.android.dialer:id/dialpad_voice_call_button")).click();
		
		

	}

}
