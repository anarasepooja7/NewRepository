package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactUsFillInfoPage {

	@FindBy(name="Name")
	private WebElement name;
	
	@FindBy(name="Subject")
	private WebElement subject;
	
	@FindBy(name="Email")
	private WebElement email;
	
	@FindBy(name="Message")
	private WebElement message;
	
	@FindBy(xpath="//button[text()='Submit']")
	private WebElement submitMsg;
	
	public ContactUsFillInfoPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
		
	}
	
	public void name(String name1) {
		name.sendKeys(name1);
	}
	
	public void subject(String sub) {
		subject.sendKeys(sub);
	}
	public void email(String email1) {
		email.sendKeys(email1);
	}
	
	public void message(String msg) {
		message.sendKeys(msg);
	}
	
	public void submit() {
		submitMsg.click();	
	}
}
