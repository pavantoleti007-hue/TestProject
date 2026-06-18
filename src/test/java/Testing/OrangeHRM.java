package Testing;

import Utili.BaseClass;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class OrangeHRM extends BaseClass{
  @Test
  public void login() throws IOException, InterruptedException{
	  
	  FileInputStream fis=new FileInputStream("C:\\Users\\TO20695812\\eclipse-workspace\\MavenProj\\src\\test\\java\\Utili\\PropFile");
	  Properties pro=new Properties();
	  pro.load(fis);
	  String url=pro.getProperty("url");
	  String username=pro.getProperty("username");
	  String password=pro.getProperty("password");
	  
	  invokeBrowser("chrome");
	  driver.get(url);
	  
	  //Login
	  WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	  wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))).sendKeys(username);
	  Thread.sleep(2000);
	  driver.findElement(By.name("password")).sendKeys(password);
	  Thread.sleep(2000);
	  driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
	  
	  Thread.sleep(3000);
	  driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/span/p")).click();
	  
	  
	  //Logout
	  Thread.sleep(2000);
	  driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/ul/li[4]/a")).click();
	  
  }
}