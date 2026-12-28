package cucumberOptions;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/features",
        glue = {"stepDefinations"},
//        dryRun = true,
        monochrome = true,
//        tags = "@checkoutProduct",
        plugin = {"pretty", "html:target/cucumber.html",
                "json:target/cucumber.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "rerun:target/failed_Scenarios.txt"}
)
public class TestNGTestRunner extends AbstractTestNGCucumberTests {

//    @DataProvider(parallel = true)
//    @Override
//    public Object[][] scenarios() {
//        return super.scenarios();
//    }

    //mvn test "-Dcucumber.filter.tags=@smoke -Dbrowser=chrome"
    //mvn clean verify -Ddevice=chrome -Denv=fwlwc-grantor -DwaitTime=20 -Dtags=@507514
}
