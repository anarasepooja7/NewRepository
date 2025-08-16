package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrderPage {

	@FindBy(id="order")
	private WebElement order;
	
	public OrderPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	public void order() {
		order.click();
	}
}