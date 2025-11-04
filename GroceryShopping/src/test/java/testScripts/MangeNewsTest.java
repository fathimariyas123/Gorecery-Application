package testScripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.Loginpage;
import pages.ManageNewsPage;
import shoppingAutomaticaly.TestNGBase;
import utilities.Excelutility;

public class MangeNewsTest extends TestNGBase {

	@Test(priority = 1, description = "user is able to add the new news")
	public void verifyuserisabletoaddnews() throws IOException {
		String usernamevalue = Excelutility.getStringData(0, 0, "loginpage");
		String passwordvalue = Excelutility.getStringData(0, 1, "loginpage");
		Loginpage loginpage = new Loginpage(driver);
		loginpage.verifyValidUsernameonUsernamefield(usernamevalue);
		loginpage.verifyValidPasswordonPasswordfield(passwordvalue);
		loginpage.clickLoginButton();
		HomePage homepage = new HomePage(driver);
		homepage.verifyUserisabletoClicktheNewsMoreInfoButton();
		ManageNewsPage managepage = new ManageNewsPage(driver);
		managepage.newsbtn();
		String newsadd = Excelutility.getStringData(0, 0, "managenews");
		managepage.newstext(newsadd);
		managepage.savebtn();
		/*
		 * String expected = "Manage News"; String actual = managepage.isTextEnabled();
		 * Assert.assertEquals(actual,
		 * expected,"User is able to directed to the Manageuser page");
		 */

	}

	@Test(priority = 2, description = "user is able to search the news")
	public void verifyuserisabletosearch() throws IOException {
		String usernamevalue = Excelutility.getStringData(0, 0, "loginpage");
		String passwordvalue = Excelutility.getStringData(0, 1, "loginpage");
		Loginpage loginpage = new Loginpage(driver);
		loginpage.verifyValidUsernameonUsernamefield(usernamevalue);
		loginpage.verifyValidPasswordonPasswordfield(passwordvalue);
		loginpage.clickLoginButton();
		HomePage homepage = new HomePage(driver);
		homepage.verifyUserisabletoClicktheNewsMoreInfoButton();
		ManageNewsPage managepage = new ManageNewsPage(driver);
		managepage.newssearch();
		String searchnews = Excelutility.getStringData(0, 0, "managenews");
		managepage.text(searchnews);
		managepage.search();
		String expected = "Manage News";
		String actual = managepage.isTextEnabled();
		Assert.assertEquals(actual, expected, "User is able to directed to the Manageuser page");

	}

}