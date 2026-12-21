package base;

import config.ConfigReader;
import core.DriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

/**
 * Base test class managing WebDriver lifecycle and shared test setup.
 */
public class BaseTest {
    protected final Logger log = LogManager.getLogger(getClass());
    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        String browser = ConfigReader.getBrowser();
        boolean headless = ConfigReader.isHeadless();
        int timeout = ConfigReader.getTimeoutSeconds();

        log.info("Starting browser={} headless={} timeout={}s", browser, headless, timeout);
        driver = DriverFactory.initDriver(browser, headless);
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }

    @AfterMethod(alwaysRun = true)
    public void teardown() {
        DriverFactory.quitDriver();
    }
}
