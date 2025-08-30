package stepdefinition;

import java.time.Duration;

import org.openqa.selenium.interactions.Actions;

import baseclass.BaseClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.PageObjectManager;

public class LoginStepDef extends BaseClass {
	PageObjectManager obj=new PageObjectManager(driver);
	
	
	
	@Given("User is on the login page")
	public void user_is_on_the_login_page() {
	    
	}

	@Given("Launch {string} Browser")
	public void launch_browser(String string) {
		browserLaunch(string);
	}

	@Given("open URL {string}")
	public void open_url(String string) {
	    URL(string);
	}


	@When("I will click on the search field")
	public void i_will_click_on_the_search_field() {
	    	//click(obj.getLoginScreen().search_box);
	}

	@When("I will search as {string}")
	public void i_will_search_as(String string) {
	   //sendKeys(obj.getLoginScreen().search_box, string);
	}


	@When("I will hover on Hello sign_in")
	public void i_will_hover_on_hello_sign_in() {
		Actions actions=new Actions(driver);
		actions.moveToElement(obj.getLoginScreen().Hello_signin).perform();
	}
 @And ("I will click signIn button")
 public void i_will_click_signIn_button() {
	 click(obj.getLoginScreen().sign_in);
 }

	@When("I enter a registered email address {string}")
	public void i_enter_a_registered_email_address(String string) {
	    sendKeys(obj.getLoginScreen().Email, string);
	}

	@When("I click Continue Button")
	public void i_click_continue_button() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@When("I enter a valid password {string}")
	public void i_enter_a_valid_password(String string) {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@Then("I should redirected to the Amazon home page")
	public void i_should_redirected_to_the_amazon_home_page() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@Then("my account name should be on the top right corner")
	public void my_account_name_should_be_on_the_top_right_corner() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	@When("verify the Amazon landing screen")
	public void verify_the_amazon_landing_screen() {
		 System.out.println("Landing page verification not yet implemented");
	}
	
	
}
