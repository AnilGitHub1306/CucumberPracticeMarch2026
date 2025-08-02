package stepDefination;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;
//import junit.framework.Assert;
import pageObject.LoginPage;

public class LoginTest extends BaseClassTest {
	public static LoginPage loginPageVar;

	@Given("User launch the browser")
	public void user_launch_the_browser() {
		System.out.println("1");
	}

	@When("user navigate to the url {string}")
	public void user_navigate_to_the_url(String Url) {
		System.out.println("2");
	}

	@When("User enter the valid username {string}")
	public void user_enter_the_valid_username(String UserName) {
		System.out.println("3");
	}

	@When("User enter the valid password {string}")
	public void user_enter_the_valid_password(String Password) {
		System.out.println("4");
	}

	@When("User click on login button")
	public void user_click_on_login_button() {
		System.out.println("5");
	}

	@Then("Page title should be {string}")
	public void page_title_should_be(String PageTitle) {
		System.out.println("6");
	}

	@Then("User click on menu button")
	public void user_click_on_menu_button() {
		System.out.println("7");
	}

	@Then("User click on logout button")
	public void user_click_on_logout_button() {
		System.out.println("8");
	}
	
	@Then("Error massage should be dispalyed as {string}")
	public void error_massage_should_be_dispalyed_as(String ErrorMassage) {
		System.out.println("9");
	}
	@Then("User close the browser")
	public void user_close_the_browser() {
		System.out.println("10");
	}

}
