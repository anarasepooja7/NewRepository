package script;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.annotations.Test;

import genericLibraries.BaseClass;
import pom.ContactUsFillInfoPage;
import pom.ContactUsPage;
import pom.MenuFillInfoPage;
import pom.MenuPage;
import pom.OnlineFoodDeliveryPage;
import pom.OrderPage;
import pom.ReservationFillingInfoPage;
import pom.ReservationPage;

public class OrderFoodItems extends BaseClass {
	
	@Test
	public void orderfooditems() throws FileNotFoundException, IOException, InterruptedException {
		
		OrderPage op=new OrderPage(driver);
		op.order();
		
		OnlineFoodDeliveryPage ofd=new OnlineFoodDeliveryPage(driver);
		utility.dropDown(ofd.getSelectSpecialItem(),propertyfile.getData("specialItem"));
		Thread.sleep(2000);
		ofd.foodQuantity(propertyfile.getData("quantity"));
		Thread.sleep(2000);
		utility.dropDown(ofd.getDeliveryArea(),propertyfile.getData("deliveryArea"));
		Thread.sleep(2000);
		utility.dropDown(ofd.getDeliveryType(),propertyfile.getData("deliveryType"));
		Thread.sleep(2000);
		utility.dropDown(ofd.getSelectFoodItem(),propertyfile.getData("foodItem"));
		ofd.submit();
		
		Thread.sleep(3000);
		ContactUsPage cp=new ContactUsPage(driver);
		cp.contact();
		
		Thread.sleep(3000);
		ContactUsFillInfoPage page=new ContactUsFillInfoPage(driver);
		page.name(propertyfile.getData("name"));
		Thread.sleep(2000);
		page.subject(propertyfile.getData("subject"));
		Thread.sleep(2000);
		page.email(propertyfile.getData("email"));
		Thread.sleep(2000);
		page.message(propertyfile.getData("msg"));
		page.submit();
		
		ReservationPage rp=new ReservationPage(driver);
		rp.click();
		
		Thread.sleep(3000);
		ReservationFillingInfoPage rfi=new ReservationFillingInfoPage(driver);
		rfi.name(propertyfile.getData("nameP"));
		Thread.sleep(2000);
		rfi.email(propertyfile.getData("emailP"));
		Thread.sleep(2000);
		rfi.phone(propertyfile.getData("phone"));
		Thread.sleep(2000);
		rfi.date(propertyfile.getData("date"));
		Thread.sleep(2000);
		rfi.time(propertyfile.getData("time"));
		Thread.sleep(2000);
		utility.dropDown(rfi.getNoOfPerson(),propertyfile.getData("noofperson"));
		Thread.sleep(2000);
		rfi.sub();
		

		MenuPage mp=new MenuPage(driver);
		mp.menuClick();
		
		Thread.sleep(2000);
		MenuFillInfoPage mip=new MenuFillInfoPage(driver);
		mip.item1Click();
		Thread.sleep(2000);
		mip.item2Click();
		
	}

}
