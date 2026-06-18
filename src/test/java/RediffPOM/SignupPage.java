package RediffPOM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SignupPage {
	WebDriver driver;
	public SignupPage(WebDriver driver) {
		this.driver=driver;
	}
	By userID=By.name("username");
	By password=By.name("password");
	By confirmpassword=By.name("repeatedPassword");
	By firstname=By.name("firstName");
	By lastname=By.name("lastName");
	By email=By.name("email");
	By phone=By.name("phone");
	By Address1=By.name("address1");
	By Address2=By.name("address2");
	By city=By.name("city");
	By State=By.name("state");
	By Zip=By.name("zip");
	By country=By.name("country");
	
	By signupbutton=By.xpath("//*[@id=\"jpetstore-content\"]/div[2]/div/div/form/div/button");
	
	public WebElement userID() {
		return driver.findElement(userID);
		
	}
	public WebElement Password() {
		return driver.findElement(password);
		
	}
	public WebElement CPassword() {
		return driver.findElement(confirmpassword);
		
	}
	public WebElement First() {
		return driver.findElement(firstname);
		
	}
	public WebElement Last() {
		return driver.findElement(lastname);
		
	}
	public WebElement Email() {
		return driver.findElement(email);
		
	}
	public WebElement Phone() {
		return driver.findElement(phone);
		
	}
	public WebElement A1() {
		return driver.findElement(Address1);
		
	}
	public WebElement A2() {
		return driver.findElement(Address2);
		
	}
	public WebElement City() {
		return driver.findElement(city);
		
	}
	public WebElement State() {
		return driver.findElement(State);
		
	}
	public WebElement Zip() {
		return driver.findElement(Zip);
		
	}
	public WebElement Country() {
		return driver.findElement(country);
		
	}
	public void signupbutton() {
		driver.findElement(signupbutton).click();;
		
	}
}
