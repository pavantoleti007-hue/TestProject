package RediffTCs;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Utili.BaseClass;
public class ExcelProj extends BaseClass{
		@BeforeMethod
		public void OpenBrowser(){
			invokeBrowser("chrome");
		}
		@Test
		public void BrowserTest() throws IOException, InterruptedException {
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
			FileInputStream file=new FileInputStream("C:\\Users\\TO20695812\\eclipse-workspace\\MavenProj\\src\\test\\java\\Utili\\Excel.xlsx");
			
			XSSFWorkbook workbook = new XSSFWorkbook(file);
			XSSFSheet sheet = workbook.getSheet("Excel");
			
			int rows=sheet.getPhysicalNumberOfRows();
			WebElement username=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
			WebElement password=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
			
			for(int i=0;i<rows;i++) {	
				for(int j=0;j<sheet.getRow(i).getPhysicalNumberOfCells();j++) {					
					username
					.sendKeys(sheet.getRow(i).getCell(0).getStringCellValue());
					password
					.sendKeys(sheet.getRow(i).getCell(1).getStringCellValue());
			
					Thread.sleep(1000);
					
					username.sendKeys(Keys.CONTROL+ "a");
					username.sendKeys(Keys.DELETE);
					password.sendKeys(Keys.CONTROL+ "a");
					password.sendKeys(Keys.DELETE);
				}
			}
		}
		@AfterMethod
		public void CloseBrowser() throws InterruptedException {
			closeBrowser();
		}
}