package StepDef;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HRMSSteps {
	WebDriver driver;
	
	@Given("user is on HRMS login page")
	public void user_is_on_hrms_login_page() {
	    System.out.println("Invoke the Browser");
	    driver=new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}

	@When("user enters username as {string} and {string}")
	public void user_enters_username_as_and(String name, String password) throws InterruptedException {
		//Identify Web Elements
	    driver.findElement(By.name("username")).sendKeys(name);
	    driver.findElement(By.name("password")).sendKeys(password);
	    
	    driver.findElement(By.xpath("//button[@type='submit']")).click();
	    
	    Thread.sleep(1000);
	}

	@Then("user login validation is {string}")
	public void user_should_be_able_login_if_credentials_are_matched(String result) throws InterruptedException {
	    String Expectedurl="dashboard";
	    Thread.sleep(3000);
	    //Validation -> If you want to use this, need to change HRMS feature "Then line", remove the string.
	    /*
	    if(driver.getCurrentUrl().contains(Expectedurl)) {
	    	System.out.println("Valid Credentials");
	    }
	    else {
	    	System.out.println("Invalid Credentials");
	    }
	    */
	    boolean isLoggedin=driver.getCurrentUrl().contains(Expectedurl);
	    if(result.equalsIgnoreCase("pass")) {
	    	Assert.assertTrue(isLoggedin);
	    	System.out.println("Credentials are Valid");
	    }
	    else {
	    	Assert.assertFalse(isLoggedin);
	    	System.out.println("Invalid Credentials..");
	    }
	    Thread.sleep(2000);
	    driver.quit();
	}
}
