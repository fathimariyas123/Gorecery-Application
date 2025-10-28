package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AdminUserpage {
	public WebDriver driver;
	public	AdminUserpage(WebDriver driver) {
		
	this.driver=driver;
	PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//a[@class='btn btn-rounded btn-danger']") WebElement newbutton;
	@FindBy(id ="username") WebElement enterUsername;
	@FindBy(id="password") WebElement enterPassword;
	@FindBy(id="user_type") WebElement usertype;
	@FindBy(xpath = "//button['type=\"submit\"' and @name ='Create']") WebElement save;
	@FindBy(xpath = "//a[contains(@href, 'javascript:void(0)') and contains(@class,' btn-primary')]") WebElement searchbutton;
	@FindBy(id="un") WebElement serachUser;
	@FindBy(id="ut") WebElement UserType;
	@FindBy(name="Search") WebElement SearchButton;
	@FindBy(xpath="//a[@class='btn btn-rounded btn-warning']") WebElement resetbutton;
	@FindBy(xpath="//h1[text()='Admin Users']") WebElement textadminuser;
	
	public void toAddaNewUser()
	{
		newbutton.click();
		Select select = new Select(usertype);
		select.selectByIndex(1);
	}
	public void enterUserName(String name)
	{
		enterUsername.sendKeys(name);
	}
	public void enterPassword(String password)
	{
		enterPassword.sendKeys(password);
	}
	public void clickSavebutton()
	{
		save.click();
	}
	public void clickSearchButton()
	{
		searchbutton.click();
	}
    public void enterSearchName(String searchuser)
    {
    	serachUser.sendKeys(searchuser);
    }
    public void SelectType()
    {
    	Select select = new Select(UserType);
    	select.selectByVisibleText("Admin");
    }
    public void clickSearchbutton()
    {
    	SearchButton.click();
    }
    public void clickResetButton()
    {
    	resetbutton.click();
    }
    public String isTextDisplayed()
    {
    	return textadminuser.getText();
    }
}