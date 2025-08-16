package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactUsPage {

	@FindBy(id="contactus")
	private WebElement contactUs;
	
	public ContactUsPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	public void contact() {
		contactUs.click();
	}
}
