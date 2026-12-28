package pageObjects;

import org.openqa.selenium.WebDriver;

public class PageObjectManager {

    // Page factory modal
    public LandingPage landingPage;
    public OfferPage offerPage;
    public CheckoutPage checkoutPage;
    public WebDriver driver;
    public PageObjectManager(WebDriver driver){
        this.driver=driver;
    }
    public LandingPage getLandingPage(){
        landingPage = new LandingPage(driver);
        return landingPage;
    }

    public CheckoutPage getCheckoutPage(){
        checkoutPage = new CheckoutPage(driver);
        return checkoutPage;
    }
    public OfferPage getOfferPage(){
         offerPage = new OfferPage(driver);
         return offerPage;
    }

    public CheckoutPage checkoutPage() {
        checkoutPage = new CheckoutPage(driver);
        return checkoutPage;
    }
}
