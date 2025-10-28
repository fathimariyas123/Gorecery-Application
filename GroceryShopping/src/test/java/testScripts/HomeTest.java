package testScripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.TestNG;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.Loginpage;
import shoppingAutomaticaly.TestNGBase;
import utilities.Excelutility;

public class HomeTest extends TestNGBase {
	
	@Test
	public void verifyUserisabletoSuccessfulLogout() throws IOException 
	{
		String usernamevalue = Excelutility.getStringData(0, 0, "Loginpage");
		String passwordvalue = Excelutility.getStringData(0, 1, "Loginpage");
		
		Loginpage loginpage = new Loginpage(driver);
		loginpage.verifyValidUsernameonUsernamefield(usernamevalue);
		loginpage.verifyValidPasswordonPasswordfield(passwordvalue);
		loginpage.clickLoginButton();
		HomePage homepage = new HomePage(driver);
		homepage.verifyUserisabletoClicktheAdminIcon();
		homepage.verifyUserisabletoClicktheLogoutIcon();
		String expected="7rmart supermarket";
		String actual=homepage.isTitleDisplayed();
		Assert.assertEquals(actual,expected ,"user is able to login");
	}
}
