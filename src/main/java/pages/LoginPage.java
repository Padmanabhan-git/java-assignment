package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    private WebDriver driver;

    // Updated Locators
    private By userIdInput = By.id("formEmail");
    private By passwordInput = By.id("formPassword");
    private By loginButton = By.cssSelector("button.login-button[type='submit']");
    private By passwordToggle = By.cssSelector("img.passowrd-visible[alt*='Visible']");
    private By errorMsg = By.xpath("//*[contains(@class,'error') or contains(text(),'Invalid')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getUserIdInput() {
        return driver.findElement(userIdInput);
    }

    public WebElement getPasswordInput() {
        return driver.findElement(passwordInput);
    }

    public WebElement getLoginButton() {
        return driver.findElement(loginButton);
    }

    public WebElement getPasswordToggle() {
        return driver.findElement(passwordToggle);
    }

    public WebElement getErrorMsg() {
        return driver.findElement(errorMsg);
    }

    // Test methods
    public boolean isLoginButtonEnabled() {
        return getLoginButton().isEnabled();
    }

    public boolean isPasswordMasked() {
        return getPasswordInput().getAttribute("type").equals("password");
    }

    public void clickPasswordToggle() {
        getPasswordToggle().click();
    }

    public void enterUserId(String userId) {
        getUserIdInput().sendKeys(userId);
    }

    public void enterPassword(String password) {
        getPasswordInput().sendKeys(password);
    }

    public void clickLoginButton() {
        getLoginButton().click();
    }

    public String getErrorMessageText() {
        return getErrorMsg().getText();
    }
}
