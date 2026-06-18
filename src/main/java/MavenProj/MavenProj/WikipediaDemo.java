package MavenProj.MavenProj;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import Util.BaseClass;

public class WikipediaDemo extends BaseClass{ //Clicking on a Link in a website by giving input as "English"
	public static void main(String[] args) throws InterruptedException{
		try {
			invokeBrowser("Chrome");
			driver.navigate().to("https://www.wikipedia.org/");
			WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("English"))).click();
		}
		catch(Exception e) {
			System.out.println("Did not click on English");
			closeBrowser();
		}
		finally {
			System.out.println("Try/catch executed");
			closeBrowser();
		}	
	}
}







/* First code in wikipedia and upper one is for extending with base class
package selenium;
 
import java.time.Duration;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
 
public class WikipediaDemo {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		//  invoke the browser
		//call the function
		try
		{
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.navigate().to("https://www.wikipedia.org/");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(
		        By.linkText("English"))).click();
		}
		catch(Exception e)
		{
		//driver.findElement(By.partialLinkText("English")).click();
			System.out.println("Did not click on English link");		
			closeBrowser();
		}
		finally
		{
			System.out.println("We are done with try/catch block");
		}
	}
	
	public static void closeBrowser() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.quit();
	}
 
}
*/
