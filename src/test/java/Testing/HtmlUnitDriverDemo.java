package Testing;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class HtmlUnitDriverDemo {
	@Test
	public void htmldriver() {
			ChromeOptions options=new ChromeOptions();
			options.addArguments("--headless");
			WebDriver driver=new ChromeDriver(options);
			driver.get("https://login.salesforce.com/");
			driver.getTitle();
			
			driver.quit();
	}
}
