import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class DataDrivenTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/login");
    }

    // Data Provider - test ke liye data ka source
    @DataProvider(name = "loginData")
    public Object[][] getData() {
        return new Object[][] {
            {"tomsmith", "SuperSecretPassword!"},
            {"wrongUser", "wrongPassword"}
        };
    }

    // Ye test @DataProvider se data lega, aur har row ke liye alag se chalega
    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password) {
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.cssSelector("button.radius")).click();

        String message = driver.findElement(By.id("flash")).getText();
        System.out.println("Username: " + username + " | Message: " + message);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
