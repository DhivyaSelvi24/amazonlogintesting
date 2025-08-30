package pageObject;

import org.openqa.selenium.WebDriver;

import baseclass.BaseClass;
import locators.LoginScreen;

public class PageObjectManager extends BaseClass{

	public PageObjectManager(WebDriver driver) {
		this.driver=driver;
	}
	private LoginScreen loginscreen;
	public LoginScreen getLoginScreen() {
		if(loginscreen==null) {
			 loginscreen=new LoginScreen(driver);
		}
		return loginscreen;
	}
}
