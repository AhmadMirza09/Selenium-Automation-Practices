import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class HoverTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/hovers");
    }

    @Test
    public void hoverTest() throws InterruptedException {
        Thread.sleep(2000);

        Actions actions = new Actions(driver);

        WebElement userImage = driver.findElement(By.cssSelector(".figure"));
        actions.moveToElement(userImage).perform();

        Thread.sleep(3000);

        String caption = driver.findElement(By.cssSelector(".figcaption h5")).getText();
        System.out.println("Caption: " + caption);

        Assert.assertTrue(caption.length() > 0);

        Thread.sleep(3000);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
