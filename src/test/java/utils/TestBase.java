
package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class TestBase {

    WebDriver driver;

    public WebDriver WebDriverManager() throws IOException {

        // Load global properties
        FileInputStream fis = new FileInputStream(
                System.getProperty("user.dir")
                        + "/src/test/resources/global.properties");

        Properties prop = new Properties();
        prop.load(fis);
        fis.close();

        String url = prop.getProperty("QAUrl");

        // Read browser from Maven or properties file
        String browser_properties = prop.getProperty("browser");
        String browser_maven = System.getProperty("browser");

        String browser = browser_maven != null
                ? browser_maven
                : browser_properties;

        if (browser == null || browser.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Browser is not configured!");
        }

        System.out.println("Selected Browser: " + browser);

        if (driver == null) {

            if (browser.equalsIgnoreCase("chrome")) {

                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();

            } else if (browser.equalsIgnoreCase("firefox")) {

                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();

            } else {

                throw new IllegalArgumentException(
                        "Unsupported browser: " + browser);
            }

            System.out.println("Browser initialized successfully.");

            driver.manage().window().maximize();
            driver.get(url);
        }

        return driver;
    }
}
