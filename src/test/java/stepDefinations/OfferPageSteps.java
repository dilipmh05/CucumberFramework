package stepDefinations;

import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.testng.Assert;
import pageObjects.OfferPage;
import pageObjects.PageObjectManager;
import utils.TestContestSetup;

import java.util.Set;

import io.cucumber.java.en.When;

public class OfferPageSteps {
    TestContestSetup testContestSetup;
    PageObjectManager pageObjectManager;
    OfferPage offerPage;

    public OfferPageSteps(TestContestSetup testContestSetup) {
        this.testContestSetup = testContestSetup;
    }

    @When("I switch to the newly opened window")
    public void iSwitchToTheNewlyOpenedWindow() {
        testContestSetup.genericUtils.switchToChildWindow();
    }

    @When("^I search for product using short name \"([^\"]*)\"$")
    public void iSearchForProductUsingShortName(String shortName) {
        offerPage = testContestSetup.pageObjectManager.getOfferPage();

        offerPage.searchItem(shortName);
        offerPage.getProductName();
        testContestSetup.offerPageproductName = offerPage.getProductName().trim();
        System.out.println("Offer Page Product Name: " + testContestSetup.offerPageproductName);
    }

    @Then("I see offer page product name equal to landing page")
    public void iSeeOfferPageProductNemeEqualToLandingpage() throws InterruptedException {
        Thread.sleep(5000);
        System.out.println(testContestSetup.offerPageproductName + "this was landing product name");
        System.out.println(testContestSetup.landingPageProductName + "this was offer product name");

        Assert.assertEquals(testContestSetup.offerPageproductName, testContestSetup.landingPageProductName);

    }


}
