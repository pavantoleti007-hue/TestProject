package Testing;

import Utili.BaseClass;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
public class TestNGExercise extends BaseClass {
		@BeforeMethod  //@BeforeClass
		public void openBrowser() {
			invokeBrowser("chrome");
		}
		@Test (priority=1)
		public void saucedemo() throws InterruptedException {
			driver.navigate().to("https://www.saucedemo.com/");
			
		}	
		@Test (priority=0 , dependsOnMethods= {"saucedemo"})
		public void OrangeHRMS() throws InterruptedException {
			driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");			
	
		}
		@AfterMethod //@BeforeClass
		public void close() throws InterruptedException{
			closeBrowser();
		}
	}