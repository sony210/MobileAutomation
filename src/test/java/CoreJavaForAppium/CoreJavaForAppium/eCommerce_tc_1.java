package CoreJavaForAppium.CoreJavaForAppium;



import java.util.List;

import org.openqa.selenium.By;
import io.appium.java_client.android.AndroidDriver;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.Activity;

public class eCommerce_tc_1 extends BaseTest{

	
//	@BeforeMethod
//    public void preSetup() {
//        // Launching the MainActivity of the app using executeScript
//        ((JavascriptExecutor) driver).executeScript("mobile: startActivity", ImmutableMap.of(
//            "intent", "com.androidsample.generalstore/com.androidsample.generalstore.MainActivity"));
//    }

	//testcase - filling the form and validating the error message
	//want to find a product, jorda 6 rings and add it to the cart and then go to cart page and verify that jordan 6 rings is displayed
	
	@Test
	public void FillForm_ErrorMessage() throws InterruptedException {
		//driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Sony");
		driver.hideKeyboard();
		driver.findElement(By.xpath("//android.widget.RadioButton[@text='Female']")).click();
		driver.findElement(By.id("android:id/text1")).click();
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"India\"));"));
		driver.findElement(By.xpath("//android.widget.TextView[@text='India']")).click();
		//driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Bhutan\"));"));
		//driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"android:id/text1\" and @text=\"Bhutan\"]")).click();
		
		driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
		@SuppressWarnings("deprecation")
		String toastMeassge = driver.findElement(By.xpath("(//android.widget.Toast)[1]")).getAttribute("name");
		Assert.assertEquals(toastMeassge, "Please enter your name");
	}
	
	@Test
	public void FillForm_PositiveFlow() throws InterruptedException {
		//driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Sony");
		driver.hideKeyboard();
		driver.findElement(By.xpath("//android.widget.RadioButton[@text='Female']")).click();
		driver.findElement(By.id("android:id/text1")).click();
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"India\"));"));
		driver.findElement(By.xpath("//android.widget.TextView[@text='India']")).click();
		driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
		//@SuppressWarnings("deprecation")
		//Assert.assertTrue(driver.findElements(By.xpath("(//android.widget.Toast)[1]")).size()<1);
//		List<WebElement> toastMessage = driver.findElement(By.xpath("(//android.widget.Toast)[1]"));
//		Assert.assertTrue(toastMessage.size() < 1);
		
	}
}
