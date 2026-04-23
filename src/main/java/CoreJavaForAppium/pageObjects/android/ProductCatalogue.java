package CoreJavaForAppium.pageObjects.android;



import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import CoreJavaForAppium.utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ProductCatalogue extends AndroidActions{
	
	AndroidDriver driver;
	public ProductCatalogue(AndroidDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='ADD TO CART']")
	private List<WebElement> addToCart;
	
	@AndroidFindBy(id = "com.androidsample.generalstore:id/appbar_btn_cart")
	private WebElement cart;
	
	public void addItemToCartByIndex(int index)
	{
		addToCart.get(index).click();
	}
	
	public CartPage goToCartPage() throws InterruptedException
	{
		cart.click();
		Thread.sleep(2000);
		return new CartPage(driver);
	}
	
	/** Encapsulation is where we are hiding the details which are not requried to other classes 
	 How we are using encapsulation in our project is encapsulation is based about hiding the implementation details we do that by having a locators private and those wil be accessible only 
	 using public methods. in this way are we are acheving encapsulation.
	 Inheritance we are laredy using in our framework AndroidActions is one of the parent class which is having how to scroll everything, all the gestures, that appium have like long press swipes, everything
	 Now in our page object file, we are not again creating that gesture we are reusing them in our android actions class by using inheritance, actions, keyword, so we can directly call that scrool to text.
	 
	 */
}
