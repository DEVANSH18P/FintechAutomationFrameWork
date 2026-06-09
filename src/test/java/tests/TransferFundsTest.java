package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.TransferFundsPage;

public class TransferFundsTest extends BaseTest {
	@Test
	public void transferAmountTest() {
		LoginPage login = new LoginPage(driver);
		login.login("devansh", "devansh@123");
		
		TransferFundsPage transfer = new TransferFundsPage(driver);
		transfer.transferMoney("500");
	}
	

}
