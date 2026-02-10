package pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Homepage extends Basepage {

	


	public void HomePage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
    @FindBy(xpath="//a[normalize-space()='Register']")
    WebElement registerbutton;
    
    public void clickONregister()
    {
    	  registerbutton.click();
    }
	
	
	
	

}
