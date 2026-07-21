import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import java.util.Set;

public class MultipleWindowsTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/windows");
    }

    @Test
    public void handleNewWindow() throws InterruptedException {
        // Purani window ka handle save karo
        String originalWindow = driver.getWindowHandle();

        // Naya tab kholne wala link click karo
        driver.findElement(By.linkText("Click Here")).click();
        Thread.sleep(2000);

        // Saari open windows ki list nikalo
        Set<String> allWindows = driver.getWindowHandles();

        // Naye window pe switch karo
        for (String windowHandle : allWindows) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }

        Thread.sleep(2000);
        System.out.println("New Tab Title: " + driver.getTitle());
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
