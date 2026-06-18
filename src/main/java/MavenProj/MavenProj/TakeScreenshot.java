package MavenProj.MavenProj;

import java.io.File;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import com.google.common.io.Files;

import Util.BaseClass;


public class TakeScreenshot extends BaseClass{

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		invokeBrowser("Chrome");
		driver.navigate().to("https://www.way2automation.com/way2auto_jquery/index.php");
		
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		Files.copy(src, new File("./screenshot/"+"screenshot-"+System.currentTimeMillis()+".png"));
		
		driver.close();
	}
}
