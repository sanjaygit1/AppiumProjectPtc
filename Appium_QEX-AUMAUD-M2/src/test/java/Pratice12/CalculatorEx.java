package Pratice12;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class CalculatorEx {

	public static void main(String[] args) throws Throwable {
		
		DesiredCapabilities dc = new DesiredCapabilities();
		dc.setCapability("platformName", "android");
		dc.setCapability("automationName", "uiautomator2");
		dc.setCapability("appium:deviceName", "Galaxy S20 Ultra LTE");
		dc.setCapability("appium:udid", "R5CN303BF1N");
		dc.setCapability("unlockType", "pattern");
		dc.setCapability("unlockKey", "7586");
		dc.setCapability("appPackage", "com.sec.android.app.popupcalculator");
		dc.setCapability("appActivity", "com.sec.android.app.popupcalculator.Calculator");
		
		URL url=new URL("http://127.0.0.1:4723");
		AndroidDriver driver=new AndroidDriver(url,dc);
		
		driver.findElement(AppiumBy.accessibilityId("2")).click();
		driver.findElement(AppiumBy.accessibilityId("Plus")).click();
		driver.findElement(AppiumBy.accessibilityId("6")).click();
		
		Thread.sleep(1000);
		
//		System.out.println(driver.findElement(AppiumBy.id("com.sec.android.app.popupcalculator:id/calc_tv_result")).getText());
		driver.findElement(AppiumBy.accessibilityId("Equal")).click();
		System.out.println(driver.findElement(AppiumBy.id("com.sec.android.app.popupcalculator:id/calc_edt_formula")).getText());
	}

}
