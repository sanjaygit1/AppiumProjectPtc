package pratice;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class CalculatorEx {

	public static void main(String[] args) throws Throwable {
		
	DesiredCapabilities dc=new DesiredCapabilities();
	dc.setCapability("platformName", "Android");
	dc.setCapability("appium:automationName", "uiAutomator2");
	dc.setCapability("appium:deviceName", "Galaxy S20 Ultra LTE");
	dc.setCapability("appium:udid", "R5CN303BF1N");
	dc.setCapability("unlockType", "pattern");
	dc.setCapability("unlockKey", "7586");
	dc.setCapability("appPackage", "com.sec.android.app.popupcalculator");   // remove space
	dc.setCapability("appActivity", "com.sec.android.app.popupcalculator.Calculator");
	

	URL url = new URL("http://127.0.0.1:4723");
//	AppiumDriver driver = new AppiumDriver(url,dc);
	AndroidDriver driver = new AndroidDriver(url, dc);
	driver.findElement(AppiumBy.accessibilityId("2")).click();
	driver.findElement(AppiumBy.accessibilityId("0")).click();
	driver.findElement(AppiumBy.accessibilityId("0")).click();
	driver.findElement(AppiumBy.accessibilityId("0")).click();
	
	driver.findElement(AppiumBy.accessibilityId("Plus")).click();

	driver.findElement(AppiumBy.accessibilityId("2")).click();
	driver.findElement(AppiumBy.accessibilityId("0")).click();
	driver.findElement(AppiumBy.accessibilityId("0")).click();
//	driver.findElement(AppiumBy.accessibilityId("Equal")).click();
	
	Thread.sleep(1000);

	//DOWN before Equals to
	System.out.println(driver.findElement(AppiumBy.id("com.sec.android.app.popupcalculator:id/calc_tv_result")).getText());
//	
	//UP after Click On Equals
	driver.findElement(AppiumBy.accessibilityId("Equal")).click();
	System.out.println(driver.findElement(AppiumBy.id("com.sec.android.app.popupcalculator:id/calc_edt_formula")).getText());
//	
	
	
	
	
	
	}
}
