package Testing;

import Utili.BaseClass;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterDemo extends BaseClass{
		
		//When we declare Parameters in XML file, we can't run this file in Java Program. 
		//It can be run through XML
	
		@Parameters({"browser"}) //Coming from XML file.
		@Test
		public void OrangeDemo(String browser) {
			invokeBrowser(browser);
			driver.get("https://www.saucedemo.com/");
		}
	}




