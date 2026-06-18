package MavenProj.MavenProj;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import Util.BaseClass;

public class DoubleClickDemo extends BaseClass{

	public static void main(String[] args) throws InterruptedException{
		invokeBrowser("chrome");
		driver.get("");
		Actions act=new Actions(driver);
		Thread.sleep(1000);
		WebElement elmnt=driver.findElement(By.id("doubleClickBtn"));
		act.doubleClick(elmnt).perform();
		Thread.sleep(1000);
		//screenShot();
		driver.close();
		
		
		
		//drag and drop demo
		WebElement source = driver.findElement(By.id("draggable"));
		//target
		WebElement target= driver.findElement(By.id("droppable"));
		/*
		* act.dragAndDrop(source, target).perform();
		*/
		act.clickAndHold(source).moveToElement(target).release().build().perform();
		System.out.println(driver.getTitle());
	}

}
