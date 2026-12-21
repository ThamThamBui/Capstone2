package student;

import base.BaseTest;
import config.ConfigReader;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;
import pages.student.ElearningLoginPage;

public class ElearningLoginTest extends BaseTest {

    @Test(description = "Smoke: Login page renders sign-in form")
    public void testLoginPageLoads() {
        ElearningLoginPage loginPage = new ElearningLoginPage(driver, wait);
        loginPage.open();
        Assert.assertTrue(loginPage.isOnLoginPage(), "Login button should be visible on login page");
    }

    @Test(description = "Smoke: Student login with environment credentials")
    public void testLoginSuccess() {
        String user = ConfigReader.getEnv("TEST_STUDENT_USER");
        String pass = ConfigReader.getEnv("TEST_STUDENT_PASS");
        if (user == null || pass == null) {
            throw new SkipException("Set TEST_STUDENT_USER and TEST_STUDENT_PASS environment variables to run login smoke test.");
        }

        ElearningLoginPage loginPage = new ElearningLoginPage(driver, wait);
        loginPage.open();
        loginPage.login(user, pass);

        Assert.assertFalse(driver.getCurrentUrl().contains("/login"),
                "User should navigate away from /login after successful login");
    }
}
