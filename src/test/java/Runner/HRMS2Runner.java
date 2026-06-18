package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
 
@CucumberOptions(
		features = "src/test/java/feature/HRMS2.feature",
		glue="stepDef2", monochrome=true,
		
		plugin= {"pretty","html:target/HRMS2.html"}
		)
public class HRMS2Runner extends AbstractTestNGCucumberTests{
 
}