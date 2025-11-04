package testScripts;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import shoppingAutomaticaly.*;
import pages.Loginpage;
import pages.Loginpage;
import utilities.Excelutility;
import utilities.Excelutility;

public class LoginTest extends TestNGBase {
	@Test(priority = 1, description = "user is trying to login with invalid credentials", groups = { "smoke" })
	public void verifyUserwithValidCredentials() throws IOException {
		String usernamevalue = Excelutility.getStringData(0, 0, "loginpage");
		String passwordvalue = Excelutility.getStringData(0, 1, "loginpage");

		Loginpage loginpage = new Loginpage(driver);
		loginpage.verifyValidUsernameonUsernamefield(usernamevalue);
		loginpage.verifyValidPasswordonPasswordfield(passwordvalue);
		loginpage.clickLoginButton();
		Boolean dashboard = loginpage.isdashboarddisplayed();
		Assert.assertTrue(dashboard, "user is not able to login with valid credentials");
	}

	@Test(priority = 2, description = "user is trying to login with invalid credentials", retryAnalyzer = retry.Retry.class)
	public void verifyUserwithInvalidUsernameAndValidPassword() throws IOException {
		String usernamevalue = Excelutility.getStringData(1, 0, "loginpage");
		String passwordvalue = Excelutility.getStringData(1, 1, "loginpage");

		Loginpage loginpage = new Loginpage(driver);
		loginpage.verifyValidUsernameonUsernamefield(usernamevalue);
		loginpage.verifyValidPasswordonPasswordfield(passwordvalue);
		loginpage.clickLoginButton();
		String expected = "7rmart supermarket";
		String actual = loginpage.isTitleDisplayed();
		Assert.assertEquals(actual, expected, "user is able to login");
	}

	@Test(priority = 3, description = "user is trying to login with invalid credentials")
	public void verifyUserwithValidUsernameAndInvalidPassword() throws IOException {
		String usernamevalue = Excelutility.getStringData(2, 0, "loginpage");
		String passwordvalue = Excelutility.getStringData(2, 1, "loginpage");

		Loginpage loginpage = new Loginpage(driver);
		loginpage.verifyValidUsernameonUsernamefield(usernamevalue);
		loginpage.verifyValidPasswordonPasswordfield(passwordvalue);
		loginpage.clickLoginButton();
		String expected = "7rmart supermarket";
		String actual = loginpage.isTitleDisplayed();
		Assert.assertEquals(actual, expected, "user is able to login");
	}

	@Test(priority = 4, description = "user is trying  to login with invalid credentials", groups = {
			"smoke" }, dataProvider = "loginProvider")
	public void verifyINalidusernameandInvalidPassword(String usernamevalue, String passwordvalue) throws IOException {

		/*
		 * String usernamevalue = Excelutility.getStringData(3, 0, "loginpage"); String
		 * passwordvalue = Excelutility.getStringData(3, 1,"loginpage");
		 */

		Loginpage loginpage = new Loginpage(driver);
		loginpage.verifyValidUsernameonUsernamefield(usernamevalue);
		loginpage.verifyValidPasswordonPasswordfield(passwordvalue);
		loginpage.clickLoginButton();
		String expected = "7rmart supermarket";
		String actual = loginpage.isTitleDisplayed();
		Assert.assertEquals(actual, expected, "user is able to login");

	}

	@DataProvider(name = "loginProvider")
	public Object[][] getDataFromDataProvider() throws IOException {

		return new Object[][] { new Object[] { "admin", "admin22" }, new Object[] { "admin123", "123" },
				// new Object[] {ExcelUtility.getStringData(3,
				// 0,"Login"),ExcelUtility.getStringData(3,1 ,"Login")}
		};
	}

}
