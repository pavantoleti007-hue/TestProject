package MavenProj.MavenProj;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import Util.BaseClass;
public class SelectDemo extends BaseClass{

	public static void main(String[] args) throws InterruptedException{
		// TODO Auto-generated method stub
		invokeBrowser("Chrome");
		driver.get(" ");
		WebElement select = driver.findElement(By.name("dropdown-class-example"));
		Select sel = new Select(select);
		Thread.sleep(1000);
		sel.selectByIndex(1);
		Thread.sleep(1000);
		sel.selectByValue("option2");
		Thread.sleep(1000);
		sel.selectByVisibleText("Option3");
		
		//auto suggestion handling
		WebElement autosuggest = driver.findElement(By.cssSelector("input[id='autocomplete']"));
		autosuggest.sendKeys("India");
		Thread.sleep(2000);//explicit wait->webdriverwait
		autosuggest.sendKeys(Keys.ARROW_DOWN,Keys.ARROW_DOWN,Keys.ENTER);
		
		
	}

}
