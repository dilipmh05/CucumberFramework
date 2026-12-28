package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OfferPage {
    public WebDriver driver;
    public OfferPage(WebDriver driver) {
        this.driver = driver;
    }
    private By searchBox = By.xpath("//input[@type='search']");
    private By productName = By.xpath("//tbody/tr/td[1]");
    public void searchItem(String shortName) {
        driver.findElement(searchBox).clear();
        driver.findElement(searchBox).sendKeys(shortName);
    }
    public String getProductName(){
        return driver.findElement(productName).getText();
    }
}
