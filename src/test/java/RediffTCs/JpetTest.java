package RediffTCs;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import RediffPOM.SignupPage;
import Utili.BaseClass;
public class JpetTest extends BaseClass {
	SignupPage s1;
	
	@BeforeMethod
	public void url() {
		invokeBrowser("chrome");
	}
	@Test
	public void Testcase() throws InterruptedException {
		driver.get("https://jpetstore.aspectran.com/account/newAccountForm");
		s1=new SignupPage(driver);
		s1.userID().sendKeys("pavan");
		s1.Password().sendKeys("Pavan123");
		s1.CPassword().sendKeys("Pavan123");
		
		s1.First().sendKeys("Pavan");
		s1.Last().sendKeys("Toleti");
		s1.Email().sendKeys("pavan@gmail.com");
		s1.Phone().sendKeys("7286352476");
		s1.A1().sendKeys("wbeicubw");
		s1.A2().sendKeys("kwibcqlwirue");
		s1.City().sendKeys("Hyderabad");
		s1.State().sendKeys("TG");
		s1.Zip().sendKeys("533425");
		s1.Country().sendKeys("India");
		
		Thread.sleep(2000);
		
		s1.signupbutton();
	}
}
