package MavenProj.MavenProj;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import Util.BaseClass;

public class ScrollDownDemo extends BaseClass{
	public static void main(String[] args) throws InterruptedException{
		invokeBrowser("chrome");
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		/*
		//scroll down by pixels - 2000
		js.executeScript("window.scrollBy(0,2000)");
		System.out.println("Scrolled down");
		Thread.sleep(2000);
		driver.findElement(By.partialLinkText("REST ")).click();*/
		
		WebElement mousBtn = driver.findElement(By.id("mousehover"));
		js.executeScript("arguments[0].scrollIntoView(true);",mousBtn);
		Thread.sleep(2000);
		System.out.println("we are here"+mousBtn.getText());
		

	}

}
