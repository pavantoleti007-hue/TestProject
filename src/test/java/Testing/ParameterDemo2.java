package Testing;

import Utili.BaseClass;

import org.openqa.selenium.By;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
public class ParameterDemo2 extends BaseClass{
		@BeforeMethod
		public void openBrowser() {
			invokeBrowser("chrome");
		}
	
		@Parameters({"username","password"})
		@Test 
		public void login(String username,String password) {
			driver.get("https://www.saucedemo.com/");
			driver.findElement(By.id("user-name")).sendKeys(username);
			
			driver.findElement(By.id("password")).sendKeys(password);
			driver.findElement(By.id("login-button")).click();
		}
		@AfterMethod
		public void closebrowser() throws InterruptedException {
			closeBrowser();
		}
	}
