package pratice;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class Loactors {

	@Test
	public void m1() throws Throwable
	{
		DesiredCapabilities dc=new DesiredCapabilities();
		dc.setCapability("platformName", "Android");
		dc.setCapability("appium:automationName", "uiAutomator2");
		dc.setCapability("appium:deviceName", "Galaxy S20 Ultra LT");
		dc.setCapability("appium:udid", "R5CN303BF1N");
		dc.setCapability("unlockType", "pattern");
		dc.setCapability("unlockKey", "7586");
		
		dc.setCapability("appium:appPackage", "com.sec.android.app.popupcalculator");
		dc.setCapability("appium:appActivity", "com.sec.android.app.popupcalculator.Calculator");
		
		URL url = new URL("http://localhost:4723");
		AndroidDriver driver=new AndroidDriver(url,dc);
		
//		driver.findElement(AppiumBy.accessibilityId("7")).click();
//		driver.findElement(AppiumBy.accessibilityId("Plus")).click();
//		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.sec.android.app.popupcalculator:id/calc_keypad_btn_09\")")).click();
//	String txt = driver.findElement(AppiumBy.className("android.widget.TextView")).getText();
//	System.out.println(txt);
		
		
	
	
	
	}
}
