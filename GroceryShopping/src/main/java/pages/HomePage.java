package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	 WebDriver driver;
public	HomePage(WebDriver driver) {
	 	
	 this.driver=driver;
	 PageFactory.initElements(driver, this);
	 }
	
	 @FindBy(xpath = "//img[contains(@src,'com/public/assets/admin/dist/img/avatar5.png')]") WebElement admin;
	 @FindBy(xpath = "//a[contains(@href,'com/admin/logout')and@class='dropdown-item']") WebElement logout;
	
	 @FindBy(xpath = "//a[@class = 'small-box-footer' and @href='https://groceryapp.uniqassosiates.com/admin/list-admin']") WebElement moreinfos;
	 @FindBy(xpath = "//a[@class= 'small-box-footer'and @href='https://groceryapp.uniqassosiates.com/admin/list-news']") WebElement newsmoreinfo;
	 @FindBy(xpath="//b[text()='7rmart supermarket']") WebElement text;
	 

	 
	 
	
	 public void verifyUserisabletoClicktheAdminIcon()
	 {
		 admin.click();
	 }
	 public void verifyUserisabletoClicktheLogoutIcon()
	 {
		 logout.click();
	 }
	 public void verifyUserisabletoClicktheMoreInfoButton()
	 {
		 moreinfos.click();
	 }
	 public void verifyUserisabletoClicktheNewsMoreInfoButton()
	 {
		 newsmoreinfo.click();
	 }
	 public String isTitleDisplayed() {
			return text.getText();
		}

}
