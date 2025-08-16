
package pom;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OnlineFoodDeliveryPage {

	@FindBy(id="food_item")
	private WebElement selectFoodItem;
	
	@FindBy(id="special_item")
	private WebElement SelectSpecialItem;
	
	@FindBy(id="food_quantity")
	private WebElement foodQuantity;
	
	@FindBy(id="delivery_type")
	private WebElement deliveryType;
	
	@FindBy(id="delivery_area")
	private WebElement DeliveryArea;
	
	@FindBy(id="submitBtn")
	private WebElement submit;
	
	public OnlineFoodDeliveryPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	public WebElement getSelectSpecialItem() {
		return SelectSpecialItem;
	}

	public WebElement getDeliveryType() {
		return deliveryType;
	}

	public WebElement getDeliveryArea() {
		return DeliveryArea;
	}

		

	public WebElement getSelectFoodItem() {
		return selectFoodItem;
	}
	
	public void foodQuantity(String quantity) {
		foodQuantity.sendKeys(quantity);
	}
	
	public void submit() {
		submit.click();
	}
	
}
