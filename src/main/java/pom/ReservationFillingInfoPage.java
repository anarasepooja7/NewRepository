package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ReservationFillingInfoPage {
 
	@FindBy(id="name")
	private WebElement name;
	
	@FindBy(id="email")
	private WebElement email;
	
	@FindBy(id="phone")
	private WebElement phone;
	
	@FindBy(id="person")
	private WebElement NoOfPerson;
	
	@FindBy(id="time")
	private WebElement time;
	
	@FindBy(id="date")
	private WebElement date;
	
	@FindBy(id="submit")
	private WebElement submit;
	
	public ReservationFillingInfoPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
		
	}
	public void name(String name1) {
		name.sendKeys(name1);
	}
	
	public void email(String email1) {
		email.sendKeys(email1);
	}
	
	public void phone(String phone1) {
		phone.sendKeys(phone1);
			}
	
	public WebElement getNoOfPerson() {
		return NoOfPerson;
	}
	
	public void time(String time1) {
		time.sendKeys(time1);
	}
	public void date(String date1) {
		date.sendKeys(date1);
	}
	
	public void sub() {
		submit.click();
	}
}

