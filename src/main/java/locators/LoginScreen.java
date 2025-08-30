package locators;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baseclass.BaseClass;

public class LoginScreen extends BaseClass {

	public LoginScreen(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);	
	}
	@FindBy(xpath="//input[@id='twotabsearchtextbox']")
	public WebElement search_box;
	
	@FindBy(xpath="//div[@id='nav-link-accountList']/a[contains(@href,'/signin')]")
	public WebElement Hello_signin;
	
	@FindBy(xpath="//div[@id='nav-flyout-ya-signin']/a")
	public WebElement sign_in;
	
	@FindBy (xpath="//input[@type='email' and @name='email']")
	public WebElement Email;
	
	@FindBy (xpath="//input[@type='submit']")
	public WebElement continue_btn;
	
	@FindBy (xpath="//input[@type='password' and @name='password']")
	public WebElement password;
	
	@FindBy (xpath="//*[text()='Search Amazon.in']")
	public WebElement verify_landingpage;
}
