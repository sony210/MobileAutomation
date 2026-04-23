package CoreJavaForAppium.CoreJavaForAppium;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import CoreJavaForAppium.pageObjects.android.CartPage;
import CoreJavaForAppium.pageObjects.android.FormPage;
import CoreJavaForAppium.pageObjects.android.ProductCatalogue;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class eCommerce_tc_4_Hybrid extends BaseTest{

	
	//validating total amount generated functionality
	//long press on please read terms and conditions
	
	
	
	@Test(dataProvider ="getData", groups={"Smoke"})
	public void FillForm(HashMap<String,String> input) throws InterruptedException {
		
		formpage.setNameFiled(input.get("name"));
		formpage.setGender(input.get("gender"));
		formpage.setCountry(input.get("country"));
		ProductCatalogue productCatalogue = formpage.submitForm();
		//adding two products to the cart
		
		productCatalogue.addItemToCartByIndex(0);
		productCatalogue.addItemToCartByIndex(0);
		CartPage cartPage = productCatalogue.goToCartPage();
		
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//		wait.until(ExpectedConditions.attributeContains(driver.findElement(By.id("com.androidsample.generalstore:id/toolbar_title")), "text", "Cart"));
		double totalSum = cartPage.getProductSum();
		double displayFormattedSum = cartPage.getTotalAmountDisplayed();
		Assert.assertEquals(totalSum, displayFormattedSum);
		cartPage.acceptTermsConditions();
		cartPage.submitOrder();
		
		//Thread.sleep(20000);
		
//		Set<String> contexts = driver.getContextHandles();
//		for(String contextName : contexts)
//		{
//			System.out.println(contextName);
//		}
//		
//		driver.context("WEBVIEW_com.androidsample.generalstore");//chrome driver
//		
//		Thread.sleep(5000);
//		
//		driver.findElement(By.xpath("//textarea[@name='q']")).sendKeys("rahul shetty academy");
//		driver.findElement(By.xpath("//textarea[@name='q']")).sendKeys(Keys.ENTER);
//		
//		driver.pressKey(new KeyEvent(AndroidKey.BACK));
//
//		driver.context("NATIVE_APP");
		
	}
	
	/** Data Provider always expects to return a two dimensional array object.
	 this two dimensional array object will catch in our testcasea and pull the data 
	 * @return 
	 */
	
	@BeforeMethod(alwaysRun=true)
	public void preSetup()
	{
		//formpage.setActivity();
		driver.terminateApp("com.androidsample.generalstore");
		driver.activateApp("com.androidsample.generalstore");
		formpage.waitForForm();
	}
	
	@DataProvider
	public Object[][] getData() throws IOException
	{
		List<HashMap<String, String>> data = getJsonData(System.getProperty("user.dir")+"//src//test//java//CoreJavaForAppium//CoreJavaForAppium//testData/eCommerce.json");
		//return new Object[][] {{"rahul shetty","female","Argentina"},{"sony","female","India"} };
		return new Object[][] {{data.get(0)},{data.get(1)} };
	}
}
