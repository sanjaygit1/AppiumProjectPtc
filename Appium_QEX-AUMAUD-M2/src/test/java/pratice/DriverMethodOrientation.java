package pratice;

import java.net.URL;
import org.openqa.selenium.remote.DesiredCapabilities;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.ScreenOrientation; 

public class DriverMethodOrientation {

    public static void main(String[] args) throws Throwable {

        DesiredCapabilities dc = new DesiredCapabilities();
        dc.setCapability("platformName", "android");
        dc.setCapability("appium:automationName", "uiAutomator2");
        dc.setCapability("appium:deviceName", "Galaxy S20 Ultra LTE");
        dc.setCapability("appium:udid", "R5CN303BF1N");
        dc.setCapability("unlockType", "pattern");
        dc.setCapability("unlockKey", "7586");
        dc.setCapability("appPackage", "com.google.android.youtube");
        dc.setCapability("appActivity", "com.google.android.youtube.app.honeycomb.Shell$HomeActivity");

        URL url = new URL("http://127.0.0.1:4723");
        AndroidDriver driver = new AndroidDriver(url, dc);

//        ScreenOrientation screen= driver.getOrientation();
//        driver.rotate(screen.LANDSCAPE);
//        Thread.sleep(3000)``;
//        
//        driver.rotate(screen.PORTRAIT);
//        Thread.sleep(3000);
        
        driver.rotate(ScreenOrientation.LANDSCAPE);
        Thread.sleep(3000);

        driver.rotate(ScreenOrientation.PORTRAIT);
        Thread.sleep(3000);
    }
}
