package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    public WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    private By checkOutLogo = By.cssSelector("img[alt='Cart']");
    private By checkOutButton = By.xpath("//button[text()='PROCEED TO CHECKOUT']");
    By applyButton = By.cssSelector(".promoBtn");
    By placeOrder = By.xpath("//button[text()='Place Order']");

    //    By increament = By.cssSelector("GreenKart - veg and fruits kart");
    By anyButtonNameWithButtonName(String buttonName) {
        return By.xpath("//button[text()='" + buttonName + "'] | //button[normalize-space()='" + buttonName + "']");
    }

    By enterPromoCode = By.xpath("//input[@placeholder='Enter promo code']");

    By increament = By.cssSelector("a.increment");

    public void checkOutItem() throws InterruptedException {
        driver.findElement(checkOutLogo).click();
        Thread.sleep(2000);
        driver.findElement(checkOutButton).click();
    }

    public boolean promoButtonDisplayed() {
        return driver.findElement(applyButton).isDisplayed();
    }

    public boolean placeOrderButtonDisplayed() {
        return driver.findElement(placeOrder).isDisplayed();
    }

    public void addItemInCart(String itemName) {
        driver.findElement(By.xpath("//h4[contains(text(),'" + itemName + "')]//parent::div//div//button[text()='ADD TO CART']")).click();
    }

    public void enterPromoCode(String promocode) {
        driver.findElement(enterPromoCode).sendKeys(promocode);
    }

    public void clickOnButton(String buttonName) {
        driver.findElement(anyButtonNameWithButtonName(buttonName)).click();
    }

    public boolean buttonDisplayedOnUi(String buttonName) {
        return driver.findElement(anyButtonNameWithButtonName(buttonName)).isDisplayed();
    }

    public void increaseQuantity(int quantity) {
        int i = quantity - 1;
        while (i > quantity) {
            driver.findElement(increament).click();
            i--;
        }
    }
}
