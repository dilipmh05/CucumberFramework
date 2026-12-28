package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPage {
    public WebDriver driver;
    public LandingPage(WebDriver driver) {
        this.driver = driver;
    }
    By searchBox = By.xpath("//input[@type='search']");
    By productName = By.cssSelector("h4.product-name");
    private By linkTextName(String linkText)
    {
        return By.linkText(linkText);
    }
    public void searchItem(String shortName) {
        driver.findElement(searchBox).sendKeys(shortName);
    }
    public String getProductName() throws InterruptedException {
        Thread.sleep(3000);
        return driver.findElement(productName).getText();
    }
    public void clickOnLinkText(String linkText) {
        driver.findElement(linkTextName(linkText)).click();
    }
}
