package steps;

import config.ConfigReader;
import driver.BrowserFactory;
import driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class Hooks {

    @Before
    public void setup() {
        WebDriver driver = BrowserFactory.createDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getImplicitWait()));
        DriverManager.setDriver(driver);
    }

    @After
    public void teardown() {
        DriverManager.quitDriver();
    }
}
