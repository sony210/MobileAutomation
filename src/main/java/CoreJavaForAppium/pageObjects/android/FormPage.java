package CoreJavaForAppium.pageObjects.android;

import java.time.Duration;
import java.util.Map;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import com.google.common.collect.ImmutableMap;

import CoreJavaForAppium.utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class FormPage extends AndroidActions{
	
	AndroidDriver driver;
	
	public FormPage(AndroidDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
	}
	
	//driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Sony");
	@AndroidFindBy(id="com.androidsample.generalstore:id/nameField")
	private WebElement namefield;
	
	//driver.findElement(By.xpath("//android.widget.RadioButton[@text='Female']")).click();
	@AndroidFindBy(xpath="//android.widget.RadioButton[@text='Female']")
	private WebElement FemaleOption;
	
	@AndroidFindBy(xpath="//android.widget.RadioButton[@text='Male']")
	private WebElement maleOption;
	
	/**driver.findElement(By.id("android:id/text1")).click();
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Argentina\"));"));
		driver.findElement(By.xpath("//android.widget.TextView[@text='Argentina']")).click();*/
	@AndroidFindBy(id="android:id/text1")
	private WebElement countrySelection;
	
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/btnLetsShop")
	private WebElement shopButton;
	
	public void setNameFiled(String name)
	{
		new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
			.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf(namefield));
		namefield.sendKeys(name);
		driver.hideKeyboard();
	}
	
//	public void setActivity()
//	{
//		Activity activity = new Activity("com.androidsample.generalstore","com.androidsample.generalstore.MainActivity");
//		driver.startActivity(activity);
//		//Activity activity = new Activity("com.androidsample.generalstore", "com.androidsample.generalstore.MainActivity");
//        //driver.startActivity(activity);
//	}
	
	
//	public void setActivity() {
//		((JavascriptExecutor) driver).executeScript("mobile: startActivity",
//			ImmutableMap.of("intent", "com.androidsample.generalstore/.SplashActivity"));
//	}
	
	public void waitForForm() {
		new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(20))
			.until(org.openqa.selenium.support.ui.ExpectedConditions.or(
				org.openqa.selenium.support.ui.ExpectedConditions.presenceOfElementLocated(
					io.appium.java_client.AppiumBy.id("com.androidsample.generalstore:id/nameField")),
				org.openqa.selenium.support.ui.ExpectedConditions.presenceOfElementLocated(
					io.appium.java_client.AppiumBy.id("android:id/text1"))
			));
	}
	
	public void setActivity() {
		((JavascriptExecutor) driver).executeScript("mobile: startActivity",
			ImmutableMap.of(
				"intent", "com.androidsample.generalstore/.SplashActivity",
				"optionalIntentArguments", "-S"
			)
		);
	}
	
	public void setGender(String gender)
	{
		if(gender.contains("female"))
			FemaleOption.click();
		else
			maleOption.click();
	}
	
	public void setCountry(String countryName)
	{
		countrySelection.click();
		scrollToText(countryName);
		driver.findElement(By.xpath("//android.widget.TextView[@text='"+countryName+"']")).click();
		
	}
	
	public ProductCatalogue submitForm()
	{
		shopButton.click();
		return new ProductCatalogue(driver);
	}
}
