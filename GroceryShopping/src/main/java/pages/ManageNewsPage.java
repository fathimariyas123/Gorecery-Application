package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import org.apache.commons.math3.analysis.function.Add;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import net.bytebuddy.implementation.attribute.AnnotationAppender.Target.OnField;

public class ManageNewsPage {

	public WebDriver driver;

	public ManageNewsPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[@class= 'btn btn-rounded btn-danger']")
	WebElement news;
	@FindBy(xpath = "//textarea[@id='news']")
	WebElement newstextarea;
	@FindBy(xpath = "//button[@name='create']")
	WebElement newssave;
	@FindBy(xpath = "//a[@class= 'btn btn-rounded btn-primary']")
	WebElement searchbutton;
	@FindBy(xpath = "//input[@name= 'un']")
	WebElement searchtext;
	@FindBy(xpath = "//button[@name= 'Search']")
	WebElement searchbtn;
	@FindBy(xpath = "//h1[text() = 'Manage News']")
	WebElement textmanageuser;

	public void newsbtn() {
		news.click();
	}

	public void newstext(String newsadd) {

		newstextarea.sendKeys(newsadd);

	}

	public void savebtn() {
		newssave.click();
	}

	public void newssearch() {
		searchbutton.click();
	}

	public void text(String searchnews) {
		searchtext.sendKeys(searchnews);
	}

	public void search() {
		searchbtn.click();

	}

	public String isTextEnabled() {
		return textmanageuser.getText();
	}

}
