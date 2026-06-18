package Runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features="src/test/java/feature/Tester.feature",
		glue="StepDef", monochrome=true
		
		)
public class TesterRunner {

}
