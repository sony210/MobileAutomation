package CoreJavaForAppium.CoreJavaForAppium;

import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import org.openqa.selenium.remote.DesiredCapabilities;
public class AppiumBasics {
	@Test
	public void appiumTest() throws MalformedURLException, URISyntaxException{
		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName("SonyPhone API 36");
		options.setApp("C:\\Users\\sony.b\\Downloads\\Appium\\Appium\\src\\test\\java\\resources\\ApiDemos-debug.apk");
		AndroidDriver driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);      
//		 AndroidDriver driver = new AndroidDriver(
//		            new URL("http://127.0.0.1:4723/wd/hub"),
//		            caps
//		        );
	}

}
