package pratice;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class EmulatorCall {

	public static void main(String[] args) throws Throwable {
			// TODO Auto-generated method stub
		DesiredCapabilities dc = new DesiredCapabilities();
		dc.setCapability("platformName", "android");
		dc.setCapability("automationName", "uiautomator2");
		dc.setCapability("appium:deviceName", "sdk_gphone64_x86_64");
		dc.setCapability("appium:udid", "emulator-5554");
//		dc.setCapability("unlockType", "pin");
//		dc.setCapability("unlockKey", "071222");
		dc.setCapability("appPackage", "com.google.android.dialer");   // remove space
		dc.setCapability("appActivity", "com.google.android.dialer.extensions.GoogleDialtactsActivity");
//		dc.setCapability("noReset", true);

		
		URL url = new URL("http://127.0.0.1:4723");
	
		AppiumDriver driver = new AppiumDriver(url, dc);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(AppiumBy.id("com.google.android.dialer:id/dialpad_fab")).click();
		driver.findElement(AppiumBy.id("com.google.android.dialer:id/nine")).click();
		driver.findElement(AppiumBy.id("com.google.android.dialer:id/nine")).click();
		driver.findElement(AppiumBy.id("com.google.android.dialer:id/nine")).click();
		driver.findElement(AppiumBy.id("com.google.android.dialer:id/five")).click();
		driver.findElement(AppiumBy.id("com.google.android.dialer:id/six")).click();
		driver.findElement(AppiumBy.id("com.google.android.dialer:id/one")).click();
		driver.findElement(AppiumBy.id("com.google.android.dialer:id/one")).click();
		driver.findElement(AppiumBy.id("com.google.android.dialer:id/five")).click();
		driver.findElement(AppiumBy.id("com.google.android.dialer:id/three")).click();
		driver.findElement(AppiumBy.id("com.google.android.dialer:id/nine")).click();
		driver.findElement(AppiumBy.id("com.google.android.dialer:id/dialpad_voice_call_button")).click();
		Thread.sleep(10000);
		driver.findElement(AppiumBy.id("com.google.android.dialer:id/incall_end_call")).click();
		
		
		

	}

}
