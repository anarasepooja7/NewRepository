package pom;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MenuPage {

	
	@FindBy(xpath="//a[text()='Menu']")
	private WebElement menu;

	
	public MenuPage(WebDriver driver) {
		
		PageFactory.initElements(driver,this);
	}
	
	public void menuClick() {
	    
	   	    menu.click();
	}

	
}
