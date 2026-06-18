package Testing;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Utili.BaseClass;

public class log4j extends BaseClass{
	private static final Logger logger=LogManager.getLogger(log4j.class);
	
	@BeforeClass
	public void setup() {
		logger.info("Starting the browser setup");
		invokeBrowser("Chrome");
		logger.info("Browser launched");

	}
	@Test
	public void opengoogle() {
		logger.info("Navigating to Google");
		driver.navigate().to("https://www.google.com");
		logger.info("Page Title is "+driver.getTitle());
	}
	@AfterClass
	public void taerdown() {
		logger.info("Closing the Browser");
		if(driver!=null) {
			driver.quit();
		}
		logger.info("Browser Closed");
		
	}
}
