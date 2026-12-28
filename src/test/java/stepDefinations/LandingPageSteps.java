package stepDefinations;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pageObjects.LandingPage;
import utils.TestContestSetup;

public class LandingPageSteps {
    TestContestSetup testContestSetup;
    LandingPage landingpage;
    public LandingPageSteps(TestContestSetup testContestSetup){
        this.testContestSetup = testContestSetup;
    }
    @Given("user is on grean cart landing page")
    public void userIsOnGreanCartLandingPage() {
//        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
        System.out.println("first step started..");

    }
    @When("^user provide short name \"([^\"]*)\" and extract full name$")
    public void userProvideShortNameAndExtractFullName(String shortName) throws InterruptedException {
        landingpage = testContestSetup.pageObjectManager.getLandingPage();
        landingpage.searchItem(shortName);
        testContestSetup.landingPageProductName = landingpage.getProductName().split("-")[0].trim();
        System.out.println(testContestSetup.landingPageProductName + " name is extract from home page");
    }

    @And("^I click on the \"([^\"]*)\" link text$")
    public void iClickOnTheLinkText(String linktext) {
        landingpage.clickOnLinkText(linktext);
    }

    @When("^I wait for \"(\\d+)\" seconds$")
    public void waitForMinutes(int seconds) throws Throwable {
        Thread.sleep(seconds * 1000);
    }
}
