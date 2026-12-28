package stepDefinations;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pageObjects.CheckoutPage;
import utils.TestContestSetup;

public class CheckoutPageSteps {

    public TestContestSetup testContestSetup;
    CheckoutPage checkoutPage;

    public CheckoutPageSteps(TestContestSetup testContestSetup) {
        this.testContestSetup = testContestSetup;
        checkoutPage = testContestSetup.pageObjectManager.checkoutPage();
    }

    /*
    Provide product name and add single item without increase
     */
    @And("^I add \"([^\"]*)\" product which is search$")
    public void iAddProductWhichIsSearch(String quantity) {
        checkoutPage.addItemInCart(quantity);
    }

    @And("^I add \"([^\"]*)\" product quantity \"([^\"]*)\"$")
    public void iAddProductQuantity(String productName, int quantity) {
        checkoutPage.increaseQuantity(quantity);
        checkoutPage.addItemInCart(productName);
    }


    @And("I procced to checkout and validate Items")
    public void iProccedToCheckoutAndValidateItems() throws InterruptedException {
        checkoutPage.checkOutItem();
    }

    @Then("I see promo code is displayed")
    public void iSeePromoCodeIsDisplayed() {
        Assert.assertTrue(checkoutPage.promoButtonDisplayed());
    }

    @And("^I enter Promo code \"([^\"]*)\" inside text box$")
    public void iEnterPromoCodeInsideTextBox(String promocode) {
        checkoutPage.enterPromoCode(promocode);
    }

    @And("^I click on \"([^\"]*)\" button$")
    public void iClickOnButton(String buttonName) {
        checkoutPage.clickOnButton(buttonName);
    }

    @Then("^I see \"([^\"]*)\" button is displayed$")
    public void iSeeButtonIsDisplayed(String buttonName) {
        Assert.assertTrue(checkoutPage.buttonDisplayedOnUi(buttonName));
    }


}
