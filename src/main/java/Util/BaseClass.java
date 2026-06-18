package Util;
 
import java.time.Duration;
 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
 
public class BaseClass {
	public static WebDriver driver;
	//invoke the browser
	public static void invokeBrowser(String browser)
	{
		if(browser.equalsIgnoreCase("Chrome"))
		{
			driver = new ChromeDriver();
			driver.manage().window().maximize();//maximize the window
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}
		else if(browser.equalsIgnoreCase("EDGE"))
		{
			//invoke chrome browser
			//System.setProperty("webdriver.chrome.driver","D:\\Automation\\dependency\\chromedriver.exe");
			driver = new EdgeDriver();
			driver.manage().window().maximize();//maximize the window
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}		
		else if(browser.equalsIgnoreCase("firefox"))
		{
			//invoke chrome browser
			//System.setProperty("webdriver.chrome.driver","D:\\Automation\\dependency\\chromedriver.exe");
			driver = new FirefoxDriver();
			//driver.manage().window().maximize();//maximize the window
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}			
	}
	
	public static void closeBrowser() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.quit();
	}
}
 