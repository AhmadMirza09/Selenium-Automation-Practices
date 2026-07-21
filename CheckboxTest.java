import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import java.util.List;

public class CheckboxTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/checkboxes");
    }

    @Test
    public void checkFirstCheckbox() {
        // Saare checkboxes ki list nikalo
        List<WebElement> checkboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));

        // Pehla checkbox (index 0) click karo
        checkboxes.get(0).click();

        // Verify karo ab wo checked hai
        boolean isChecked = checkboxes.get(0).isSelected();
        Assert.assertTrue(isChecked);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
