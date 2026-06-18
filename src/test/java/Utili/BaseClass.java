package Utili;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.google.common.io.Files;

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
	public static void screenshot() throws IOException, InterruptedException{
		Thread.sleep(1000);
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	    Files.copy(src, new File("./screenshot/"+"screenshot-"+System.currentTimeMillis()+".png"));
	}
}
 