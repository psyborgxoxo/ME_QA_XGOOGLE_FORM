package demo.wrappers;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Wrappers {

    private static WebDriver driver;

    // Attach driver once (from TestCases @BeforeTest)
    public static void setDriver(WebDriver webDriver) {
        driver = webDriver;
    }

    /**
     * A wrapper method to send keys to a WebElement safely.
     * - Waits until element is clickable
     * - Scrolls into view
     * - Clears existing text
     * - Then sends keys
     */
    public static void sendKeys(WebElement element, String keysToSend) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(element));

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);

            element.clear();
            element.sendKeys(keysToSend);

            System.out.println("✅ Sent keys: '" + keysToSend + "' to element: " + element);
        } catch (Exception e) {
            throw new RuntimeException("❌ Failed to send keys to element: " + element, e);
        }
    }

    /**
     * A wrapper method to click a WebElement safely.
     * - Waits until element is clickable
     * - Scrolls into view
     * - Then clicks
     */
    public static void click(WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(element));

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);

            element.click();
            System.out.println("✅ Clicked element: " + element);
        } catch (Exception e) {
            throw new RuntimeException("❌ Failed to click element: " + element, e);
        }
    }
}
