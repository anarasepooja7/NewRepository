package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MenuFillInfoPage {

	@FindBy(id="v-pills-profile-tab")
	private WebElement Item1;
	
	@FindBy(id="v-pills-messages-tab")
	private WebElement Item2;
	
	public MenuFillInfoPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	public void item1Click() {
		Item1.click();
	}
	public void item2Click() {
		Item2.click();
	}
}
