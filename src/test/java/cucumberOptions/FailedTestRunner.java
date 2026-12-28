
package cucumberOptions;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "@target/failed_Scenarios.txt",
        glue = {"stepDefinations"},
        monochrome = true,
        plugin = {"pretty", "html:target/rerun-cucumber.html",
                "json:target/cucumber.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
)
public class FailedTestRunner extends AbstractTestNGCucumberTests {

    @DataProvider(parallel = true)
    @Override
    public Object[][] scenarios() {
        return super.scenarios();
    }
}


//mvn clean verify -Ddevice=chrome -Denv=fwlwc-grantor -DwaitTime=20 -Dtags=@507514
