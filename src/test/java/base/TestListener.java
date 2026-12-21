package base;

import core.DriverFactory;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * TestNG listener for Log4j2 lifecycle logging and screenshot capture on failure.
 */
public class TestListener implements ITestListener {
    private static final Logger LOG = LogManager.getLogger(TestListener.class);
    private static final DateTimeFormatter TS_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    @Override
    public void onStart(ITestContext context) {
        LOG.info("=== Suite started: {} ===", context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        LOG.info("=== Suite finished: {} ===", context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        LOG.info("TEST START: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        LOG.info("TEST PASS: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        LOG.warn("TEST SKIP: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        LOG.error("TEST FAIL: {}", testName, result.getThrowable());

        WebDriver driver = DriverFactory.getDriver();
        if (driver instanceof TakesScreenshot) {
            byte[] pngBytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Failure Screenshot - " + testName, "image/png", new ByteArrayInputStream(pngBytes), "png");
            saveLocalScreenshot(testName, pngBytes);
        }
    }

    private void saveLocalScreenshot(String testName, byte[] pngBytes) {
        try {
            Path dir = Paths.get("screenshots");
            Files.createDirectories(dir);
            String filename = testName + "_" + LocalDateTime.now().format(TS_FORMAT) + ".png";
            Files.write(dir.resolve(filename), pngBytes);
        } catch (IOException e) {
            LOG.warn("Could not save local screenshot for {}", testName, e);
        }
    }
}
