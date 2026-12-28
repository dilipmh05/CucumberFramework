package stepDefinations;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import utils.TestContestSetup;

import java.io.File;
import java.io.IOException;

public class Hooks {

    public TestContestSetup testContestSetup;

    public Hooks(TestContestSetup testContestSetup) {
        this.testContestSetup = testContestSetup;
    }

    @After
    public void afterScenario() throws IOException {
        testContestSetup.testBase.WebDriverManager().quit();
    }

    @AfterStep
    public void AddScreanshot(Scenario scenario) throws IOException {
    if(scenario.isFailed()){
        WebDriver driver = testContestSetup.testBase.WebDriverManager();
        File file = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        byte[] fileContent = FileUtils.readFileToByteArray(file);
        scenario.attach(fileContent, "image/png", "image");
    }
    }
}
