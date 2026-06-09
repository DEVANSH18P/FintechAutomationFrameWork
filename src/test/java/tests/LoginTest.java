package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest{
   @Test
	public void  validLoginTest() {
		LoginPage login = new LoginPage(driver);
		
		login.login("devansh", "devansh@123");
	}
	

}
