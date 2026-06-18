package Testing;

import Utili.BaseClass;

import org.openqa.selenium.By;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
public class PracticePageDemo extends BaseClass {
		@BeforeMethod  //@BeforeClass
		public void openBrowser() {
			invokeBrowser("chrome");
		}
		@Test (priority=1)
		public void alertDemo() throws InterruptedException {
			System.out.println("We are clicking on alert Button");
			driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
			driver.findElement(By.id("alertbtn")).click();
			//Handle Alert
			Thread.sleep(2000);
			driver.switchTo().alert().accept();	
		}	
		@Test (priority=0 , dependsOnMethods= {"alertDemo"})
		public void OrangeHRMS() throws InterruptedException {
			System.out.println("We are clicking on alert Button");
			driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");			
	
		}
		@AfterMethod //@BeforeClass
		public void close() throws InterruptedException{
			closeBrowser();
		}
	}

//For parallel execution we can include "parallel" tag in XML file. And we need to remove priority.. in this file.
