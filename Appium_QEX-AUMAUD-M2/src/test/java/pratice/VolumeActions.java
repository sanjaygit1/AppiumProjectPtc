package pratice;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class VolumeActions {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub

		DesiredCapabilities dc=new DesiredCapabilities();
		dc.setCapability("platformName", "Android");
		dc.setCapability("appium:automationName", "uiAutomator2");
		dc.setCapability("appium:deviceName", "Galaxy S20 Ultra LTE");
		dc.setCapability("appium:udid", "R5CN303BF1N");
		dc.setCapability("unlockType", "pattern");
		dc.setCapability("unlockKey", "7586");
//		dc.setCapability("appPackage", "com.sec.android.app.launcher");   // remove space
//		dc.setCapability("appActivity", "com.sec.android.app.launcher.activities.LauncherActivity");
		

		URL url = new URL("http://127.0.0.1:4723");
//		AppiumDriver driver = new AppiumDriver(url,dc);
		AndroidDriver driver = new AndroidDriver(url, dc);
		driver.pressKey(new KeyEvent(AndroidKey.VOLUME_DOWN));
		driver.pressKey(new KeyEvent(AndroidKey.VOLUME_DOWN));

		Thread.sleep(2000);
		driver.pressKey(new KeyEvent(AndroidKey.VOLUME_UP));
		driver.pressKey(new KeyEvent(AndroidKey.VOLUME_UP));
		Thread.sleep(2000);
		
		
		//BRIGNTNESS DOWN
		driver.pressKey(new KeyEvent(AndroidKey.BRIGHTNESS_DOWN));
		driver.pressKey(new KeyEvent(AndroidKey.BRIGHTNESS_DOWN));
		Thread.sleep(2000);
		
		//BRIGNTNESS UP
		driver.pressKey(new KeyEvent(AndroidKey.BRIGHTNESS_UP));
		driver.pressKey(new KeyEvent(AndroidKey.BRIGHTNESS_UP));
		Thread.sleep(2000);		
		
	}

}
