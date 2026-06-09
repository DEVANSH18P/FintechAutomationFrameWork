package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BaseTest;

public class TransferFundsPage extends BaseTest{
	WebDriver driver ;
public 	TransferFundsPage(WebDriver driver) {
	this.driver = driver;
	
}
public void transferAmountTest() {
	LoginPage login = new LoginPage(driver);
	}
private By transferFundsLink = By.linkText("Transfer Funds");

private By amount = By.id("amount");

private By transferButton = By.xpath("//input[@value='Transfer']");

public void transferMoney(String amt) {
	driver.findElement(transferFundsLink).click();
	driver.findElement(amount).sendKeys(amt);
	driver.findElement(transferButton).click();
}

}
