package CoreJavaForAppium.CoreJavaForAppium;

import java.io.FileInputStream;
import java.io.IOException;

import java.net.URI;
import java.net.URL;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.google.common.collect.ImmutableMap;

import CoreJavaForAppium.pageObjects.android.FormPage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class BaseTest extends AppiumUtils{
	
	public Process appiumProcess;
	public AndroidDriver driver ;
	public FormPage formpage;
	
	@BeforeClass(alwaysRun=true)
	public void configureAppium() throws URISyntaxException, InterruptedException, IOException
	{
		//appiumProcess = new ProcessBuilder("cmd", "/c", "appium").inheritIO().start();
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\resources\\data.properties");
		String IPAddress=System.getProperty("IPAddress")!=null ? System.getProperty("IPAddress") : prop.getProperty("IPAddress");
		System.out.println(IPAddress);
		
		prop.load(fis);
		//String IPAddress = prop.getProperty("IPAddress");
		String port = prop.getProperty("port");
		
		service = startAppiumServer(IPAddress,Integer.parseInt(port));
		Thread.sleep(5000);
		
		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName(prop.getProperty("AndroidDeviceName"));
		options.setChromedriverExecutable("C:\\Users\\sony.b\\Downloads\\chromedriver_win32109\\chromedriver.exe");
		//options.setChromedriverExecutable("C:\\Users\\sony.b\\Downloads\\chromedriver_win32\\chromedriver.exe");
		
		 
		options.setApp("C:\\Users\\sony.b\\Downloads\\Appium\\Appium\\src\\test\\java\\resources\\ApiDemos-debug.apk");
		options.setApp("C:\\Praval\\Sony\\OneDrive - Praval\\CoreJavaForAppium\\src\\test\\resources\\General-Store.apk");
		
		options.setCapability("chromedriver_autodownload", true);

		
		 //driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options); 
		 driver = new AndroidDriver(service.getUrl(), options);
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 
		 formpage = new FormPage(driver);
	}
	

	
	
	@AfterClass(alwaysRun=true)
	public void tearDown()
	{
		driver.quit();
		if (service != null) service.stop();
	}
	
}
