package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ReservationPage {

	@FindBy(xpath="//a[text()='Reservation']")
	private WebElement reservation;
	
	public ReservationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	
	public void click() {
		reservation.click();
	}
	
	
}
