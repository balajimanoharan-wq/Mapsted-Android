package cms_mobile_Base;

import java.net.URL;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.appium.java_client.android.AndroidDriver;

public class BaseTest {

    public AndroidDriver driver;

    @BeforeClass
    public void setUp() {
        try {
            DesiredCapabilities caps = new DesiredCapabilities();

            caps.setCapability("platformName", "Android");
            caps.setCapability("deviceName", "Android Device");
            caps.setCapability("automationName", "UiAutomator2");

            // 👉 Replace with your APK path
            caps.setCapability("Mapsted", "C:\\Users\\mayil\\Mapsted");

            driver = new AndroidDriver(
                    new URL("http://127.0.0.1:4723/wd/hub"),
                    caps
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}