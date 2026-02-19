package pratice;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;

public class DriverMethodBackgroundRun {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		DesiredCapabilities dc=new DesiredCapabilities();
		dc.setCapability("platformName", "Android");
		dc.setCapability("appium:automationName", "uiAutomator2");
		dc.setCapability("appium:deviceName", "Galaxy S20 Ultra LTE");
		dc.setCapability("appium:udid", "R5CN303BF1N");
		dc.setCapability("unlockType", "pattern");
		dc.setCapability("unlockKey", "7586");
		dc.setCapability("appPackage", "com.spotify.music");   // remove space
		dc.setCapability("appActivity", "com.spotify.music.MainActivity");
		
		

		URL url = new URL("http://127.0.0.1:4723");
//		AppiumDriver driver = new AppiumDriver(url,dc);
		AndroidDriver driver = new AndroidDriver(url,dc);
		Thread.sleep(4000);
//		driver.runAppInBackground(Duration.ofSeconds(10));
		ApplicationState state=driver.queryAppState("com.application.zomato");
		System.out.println(state);
		System.out.println(driver.queryAppState("com.spotify.music"));
	
	
	}

}
