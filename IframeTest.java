import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class IframeTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/iframe");
    }

    @Test
    public void handleIframe() throws InterruptedException {
        Thread.sleep(2000);

        // Step 1: iFrame ke andar switch karo
        driver.switchTo().frame("mce_0_ifr");

        // Step 2: Ab iFrame ke andar element dhoondo
        WebElement editorBody = driver.findElement(By.cssSelector("body#tinymce"));
        editorBody.click();
        editorBody.sendKeys("Hello from Selenium!");

        Thread.sleep(2000);

        String text = editorBody.getText();
        Assert.assertEquals(text, "Hello from Selenium!");

        // Step 3: Wapas main page pe aao
        driver.switchTo().defaultContent();

        Thread.sleep(2000);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
