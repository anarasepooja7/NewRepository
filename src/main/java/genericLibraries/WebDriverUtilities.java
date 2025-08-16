package genericLibraries;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class WebDriverUtilities {

	//drop down
	public void dropDown(WebElement dropdown,String text) {
		Select s=new Select(dropdown);
		s.selectByVisibleText(text);
	}
	
	//mouse hover
	public void mouseHover(WebDriver driver,WebElement ele) {
		Actions a=new Actions(driver);
		a.moveToElement(ele).perform();
	}
	
	//right click
	public void rightClick(WebDriver driver,WebElement ele) {
		Actions a=new Actions(driver);
		a.contextClick(ele).perform();;
	}
	
	
	public void doubleClick(WebDriver driver,WebElement ele) {
		Actions a=new Actions(driver);
		a.doubleClick(ele).perform();
	}
	//dragAndDrop
	public void dragAndDrop(WebDriver driver,WebElement src,WebElement dest) {
		Actions a=new Actions(driver);
		a.dragAndDrop(src, dest).perform();
	}
	
	//switch to frame
	public void switchToFrame(WebDriver driver) {
		driver.switchTo().frame(0);
	}
	
	//switch back from frame
	public void switchBackToFrame(WebDriver driver) {
		driver.switchTo().defaultContent();
	}
	
	//Alertpopup
	public void alertPopUpAccept(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
	
	//AlertPopupcancel
	public void alertPopupDismiss(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}
	
	public void scroll(WebElement ele,WebDriver driver) {
		JavascriptExecutor js=(JavascriptExecutor)driver;
	      js.executeScript("arguments[0].scrollIntoView();",ele);
	      
	      ele.click();
	}
}
