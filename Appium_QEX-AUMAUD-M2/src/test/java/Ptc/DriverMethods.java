package Ptc;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.android.AndroidDriver;

public class DriverMethods {

	public static void main(String[] args) throws Throwable {
		
		
		DesiredCapabilities dc=new DesiredCapabilities();
		dc.setCapability("platformName", "Android");
		dc.setCapability("appium:automationName", "uiAutomator2");
		dc.setCapability("appium:deviceName", "Galaxy S20 Ultra LTE");
		dc.setCapability("appium:udid", "R5CN303BF1N");
		dc.setCapability("unlockType", "pattern");
		dc.setCapability("unlockKey", "7586");
		
		URL url = new URL("http://127.0.0.1:4723");
//		AppiumDriver driver = new AppiumDriver(url,dc);
		AndroidDriver driver = new AndroidDriver(url,dc);
		
		driver.installApp("C:\\Users\\niyas\\AndroidStudioProjects\\MyApplication\\app\\build\\outputs\\apk\\debug\\app-debug.apk");
		boolean result = driver.isAppInstalled("com.example.myapplication");
		System.out.println(result);
		
		driver.activateApp("com.example.myapplication");
		Thread.sleep(3000);
		
		
		
		driver.terminateApp("com.example.myapplication");
		
		driver.removeApp("com.example.myapplication");
		boolean result1 = driver.isAppInstalled("com.example.myapplication");
		System.out.println(result1);
	}

}
