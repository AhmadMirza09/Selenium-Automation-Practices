import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class LoginPage {

    WebDriver driver;

    // Constructor - jab bhi LoginPage banega, driver receive karega
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators (sab ek jagah)
    By usernameField = By.id("username");
    By passwordField = By.id("password");
    By loginButton = By.cssSelector("button.radius");
    By messageText = By.id("flash");

    // Actions (methods jo tests use karenge)
    public void enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public String getMessage() {
        return driver.findElement(messageText).getText();
    }
}
