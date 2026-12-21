package pages.student;

import config.ConfigReader;
import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ElearningLoginPage extends BasePage {
    private static final By TAIKHOAN_INPUT = By.cssSelector(".sign-in-container input[name='taiKhoan']");
    private static final By MATKHAU_INPUT = By.cssSelector(".sign-in-container input[name='matKhau']");
    private static final By LOGIN_BTN = By.xpath("//div[contains(@class,'sign-in-container')]//button[text()='Đăng nhập']");

    public ElearningLoginPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get(ConfigReader.getBaseUrl() + "/login");
        waitForVisible(TAIKHOAN_INPUT);
    }

    public void login(String taiKhoan, String matKhau) {
        type(TAIKHOAN_INPUT, taiKhoan);
        type(MATKHAU_INPUT, matKhau);
        click(LOGIN_BTN);
    }

    public boolean isOnLoginPage() {
        return isDisplayed(LOGIN_BTN);
    }
}
