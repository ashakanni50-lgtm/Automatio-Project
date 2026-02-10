package pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Basepage {
	
WebDriver driver;
	
	public Basepage(WebDriver driver2) {
		// TODO Auto-generated constructor stub
	}

	public void BasePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

}
