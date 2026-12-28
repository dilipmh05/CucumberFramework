package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObjects.PageObjectManager;

import java.io.IOException;

public class TestContestSetup {
    public static WebDriver driver;
    public PageObjectManager pageObjectManager;
    public String landingPageProductName;
    public String offerPageproductName;
    public TestBase testBase;
    public GenericUtils genericUtils;

    public TestContestSetup() throws IOException {
        testBase = new TestBase();
        pageObjectManager = new PageObjectManager(testBase.WebDriverManager());
        genericUtils =new GenericUtils(testBase.WebDriverManager());
    }

}
