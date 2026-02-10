package testcase;


import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import pageobject.Homepage;
import pageobject.Registerpage;
import testbase.Baseclass;

public class TC_Register extends Baseclass {
	
@Test
Public void  register()

	    Homepage  hp=new Homepage(driver); 
	        hp.clickONregister();
	        
	        Registerpage rp=new Registerpage(driver);
		     rp.firstName("rahul");
		     rp.lastName("jjone");
		     rp.addressName("saket delhi");
		     rp.cityName("new delhi");
		     rp.stateName("delhi");
		     rp.zipcodeNum("110016");
		     rp.phoneNum("1234567890");
		     rp.ssnName("123");
		     rp.usernameName("rahima11");
		     rp.custPass("rahi@123");
		     rp.confPass("rahi@123");
		     rp.clickRegister();
	         
}
}