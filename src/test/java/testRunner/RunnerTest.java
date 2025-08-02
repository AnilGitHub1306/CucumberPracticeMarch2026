package testRunner;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//@RunWith(Cucumber.class)    // it is used to run cucumber with junits
@CucumberOptions(features = "Features/Login.feature", 
						glue = "stepDefination", 
						plugin = { "pretty", "summary","html:target/cucumberHtmlReport.html" }, // if missing steps are not shown even if dryrun true then use sammary
						monochrome = true, 
						tags="@fg",
						dryRun = false // make true to check if any step is missing
				)
public class RunnerTest extends AbstractTestNGCucumberTests {

	@Parameters("browser")
	@BeforeClass
	public static void setBrowser(String browser) {

		System.out.println("Browser name is : " + browser);
		if (browser.equalsIgnoreCase("chrome")) {
			System.out.println("Crome browser initilizing");

		} else if (browser.equalsIgnoreCase("firefox")) {

			System.out.println("Firefox browser initilizing");
		} else if (browser.equalsIgnoreCase("edge")) {
			System.out.println("Edge browser initilizing");
		} else {
			System.out.println("povide the currect browser name");
		}

	}

	@AfterClass
	public void tearDown() {
		System.out.println("Browser closed");
	}


}
