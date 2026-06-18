package MavenProj.MavenProj;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;

import Util.BaseClass;
public class PopupDemo extends BaseClass{

	public static void main(String[] args) throws InterruptedException{
		// TODO Auto-generated method stub
		invokeBrowser("Chrome");
		driver.get("https://rahulshettyacademy.com/AutomationPractice/%22");
		driver.findElement(By.id("alertbtn")).click();
		Thread.sleep(1000);
		
		//driver.switchTo().alert().accept();

		Alert alert=driver.switchTo().alert();
		alert.accept();
	}

}
