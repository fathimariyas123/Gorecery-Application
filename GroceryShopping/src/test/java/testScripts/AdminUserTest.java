package testScripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.AdminUserpage;
import pages.HomePage;
import pages.Loginpage;
import shoppingAutomaticaly.TestNGBase;
import utilities.Excelutility;
import utilities.RandomDataUtility;

public class AdminUserTest extends TestNGBase {
	@Test(priority = 1, description = "User is trying into add the new user and save it")
	public void verifywhetherUserisabletoAddtheNewUser() throws IOException {
		String usernamevalue = Excelutility.getStringData(0, 0, "loginpage");
		String passwordvalue = Excelutility.getStringData(0, 1, "loginpage");

		Loginpage loginpage = new Loginpage(driver);
		loginpage.verifyValidUsernameonUsernamefield(usernamevalue);
		loginpage.verifyValidPasswordonPasswordfield(passwordvalue);
		loginpage.clickLoginButton();
		HomePage homepage = new HomePage(driver);
		homepage.verifyUserisabletoClicktheMoreInfoButton();
		AdminUserpage adminuser = new AdminUserpage(driver);
		adminuser.toAddaNewUser();
		RandomDataUtility randomdata = new RandomDataUtility();
		String name = randomdata.randomUsername();
		String password = randomdata.randomPassword();
		adminuser.enterUserName(name);
		adminuser.enterPassword(password);
		adminuser.toAddaNewUser();
		adminuser.clickSavebutton();
		String expected = "Admin Users";
		String actual = adminuser.isTextDisplayed();
		Assert.assertEquals(actual, expected, "user is directed to the Admin Users Page");

	}

	@Test(priority = 2, description = "user is able to serach the exsiting user")
	public void verifyUserisabletoSearchtheUser() throws IOException {
		String usernamevalue = Excelutility.getStringData(0, 0, "loginpage");
		String passwordvalue = Excelutility.getStringData(0, 1, "loginpage");

		Loginpage loginpage = new Loginpage(driver);
		loginpage.verifyValidUsernameonUsernamefield(usernamevalue);
		loginpage.verifyValidPasswordonPasswordfield(passwordvalue);
		loginpage.clickLoginButton();
		HomePage homepage = new HomePage(driver);
		homepage.verifyUserisabletoClicktheMoreInfoButton();
		AdminUserpage searchuser = new AdminUserpage(driver);
		String name = Excelutility.getStringData(0, 0, "homepage");
		searchuser.clickSearchButton();
		searchuser.enterSearchName(name);
		searchuser.SelectType();
		searchuser.clickSearchbutton();
		String expected = "Admin Users";
		String actual = searchuser.isTextDisplayed();
		Assert.assertEquals(actual, expected, "user is directed to the Admin Users Page");
	}

	@Test(priority = 3, description = "User is able to rest the page")
	public void verifyuserisabletoReset() throws IOException {
		String usernamevalue = Excelutility.getStringData(0, 0, "loginpage");
		String passwordvalue = Excelutility.getStringData(0, 1, "loginpage");

		Loginpage loginpage = new Loginpage(driver);
		loginpage.verifyValidUsernameonUsernamefield(usernamevalue);
		loginpage.verifyValidPasswordonPasswordfield(passwordvalue);
		loginpage.clickLoginButton();
		HomePage homepage = new HomePage(driver);
		homepage.verifyUserisabletoClicktheMoreInfoButton();
		AdminUserpage resetuser = new AdminUserpage(driver);
		resetuser.clickResetButton();
		String expected = "Admin Users";
		String actual = resetuser.isTextDisplayed();
		Assert.assertEquals(actual, expected, "user is directed to the Admin Users Page");
	}
}
