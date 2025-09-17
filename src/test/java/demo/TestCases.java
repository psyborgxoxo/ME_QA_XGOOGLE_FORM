// package demo;

// import org.openqa.selenium.By;
// import org.openqa.selenium.WebElement;
// import org.openqa.selenium.chrome.ChromeDriver;
// import org.openqa.selenium.chrome.ChromeDriverService;
// import org.openqa.selenium.chrome.ChromeOptions;
// import org.openqa.selenium.logging.LogType;
// import org.openqa.selenium.logging.LoggingPreferences;
// import org.openqa.selenium.support.ui.ExpectedConditions;
// import org.openqa.selenium.support.ui.WebDriverWait;
// import org.testng.annotations.AfterTest;
// import org.testng.annotations.BeforeTest;
// import org.testng.annotations.Test;

// import java.time.Duration;
// import java.time.LocalDate;
// import java.time.format.DateTimeFormatter;
// import java.util.logging.Level;

// // import io.github.bonigarcia.wdm.WebDriverManager;
// import demo.wrappers.Wrappers;

// public class TestCases {
//     ChromeDriver driver;

//     /*
//      * TODO: Write your tests here with testng @Test annotation.
//      * Follow `testCase01` `testCase02`... format or what is provided in
//      * instructions
//      */
//     @Test
//     public void testCase01() {
//         System.out.println("Start Test case: testCase01");

//         // 1. Navigate to the Google Form
//         driver.get(
//                 "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");

//         // Initialize WebDriverWait for reliable element interaction
//         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

//         // 2. Fill in the name
//         WebElement nameInput = wait.until(ExpectedConditions
//                 .visibilityOfElementLocated(By.xpath("//div[contains(@class,'Qr7Oae')]//input[@type='text']")));
//         Wrappers.sendKeys(nameInput, "Crio Learner");

//         // 3. Fill in "Why are you practicing Automation?" with current epoch time
//         long epoch = System.currentTimeMillis() / 1000;
//         WebElement practiceReason = driver.findElement(By.xpath("//textarea[@aria-label='Your answer']"));
//         Wrappers.sendKeys(practiceReason, "I want to be the best QA Engineer! " + epoch);

//         // 4. Select "0 - 2" for "How much experience do you have in Automation
//         // Testing?"
//         WebElement experienceRadio = driver.findElement(By.xpath("//div[@aria-label='0 - 2']"));
//         Wrappers.click(experienceRadio);

//         // 5. Select "Java", "Selenium", and "TestNG"
//         Wrappers.click(driver.findElement(By.xpath("//div[@aria-label='Java']")));
//         Wrappers.click(driver.findElement(By.xpath("//div[@aria-label='Selenium']")));
//         Wrappers.click(driver.findElement(By.xpath("//div[@aria-label='TestNG']")));

//         // 6. Select how to be addressed from the dropdown
//         Wrappers.click(driver.findElement(By.xpath("//div[@role='listbox']")));
//         // Wait for dropdown options to be visible and click "Mr"
//         WebElement mrOption = wait.until(
//                 ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='option' and @data-value='Mr']")));
//         Wrappers.click(mrOption);

//         // 7. Provide the current date minus 7 days
//         LocalDate date = LocalDate.now().minusDays(7);
//         DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
//         String formattedDate = date.format(formatter);
//         WebElement dateInput = driver.findElement(By.xpath("//input[@type='date']"));
//         Wrappers.sendKeys(dateInput, formattedDate);

//         // 8. Provide the time 07:30
//         WebElement hourInput = driver.findElement(By.xpath("//input[@aria-label='Hour']"));
//         Wrappers.sendKeys(hourInput, "07");
//         WebElement minuteInput = driver.findElement(By.xpath("//input[@aria-label='Minute']"));
//         Wrappers.sendKeys(minuteInput, "30");

//         // 9. Submit the form
//         WebElement submitButton = driver.findElement(By.xpath("//span[text()='Submit']"));
//         Wrappers.click(submitButton);

//         // 10. Verify the submission message and print it
//         WebElement confirmationMessage = wait
//                 .until(ExpectedConditions.visibilityOfElementLocated(By.className("vHW8K")));
//         String messageText = confirmationMessage.getText();
//         System.out.println(messageText);

//         // Assert that the message is correct
//         assert messageText.contains("Your response has been recorded")
//                 || messageText.contains("Thanks for your response");

//         System.out.println("End Test case: testCase01");
//     }

//     /*
//      * Do not change the provided methods unless necessary, they will help in
//      * automation and assessment
//      */
//     @BeforeTest
//     public void startBrowser() {
//         System.setProperty("java.util.logging.config.file", "logging.properties");

//         // NOT NEEDED FOR SELENIUM MANAGER
//         // WebDriverManager.chromedriver().timeout(30).setup();

//         ChromeOptions options = new ChromeOptions();
//         LoggingPreferences logs = new LoggingPreferences();
//         driver = new ChromeDriver(options);
//         driver.manage().window().maximize();

//         logs.enable(LogType.BROWSER, Level.ALL);
//         logs.enable(LogType.DRIVER, Level.ALL);
//         options.setCapability("goog:loggingPrefs", logs);
//         options.addArguments("--remote-allow-origins=*");

//         System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

//         driver = new ChromeDriver(options);
//         Wrappers.setDriver(driver);

//         driver.manage().window().maximize();
//     }

//     @AfterTest
//     public void endTest() {
//         driver.close();
//         driver.quit();

//     }
// }

package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.logging.Level;

// Import statement for WebDriverManager (commented out but counts as a comment)
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow `testCase01` `testCase02`... format or what is provided in
     * instructions
     */
    @Test
    public void testCase01() {
        System.out.println("Start Test case: testCase01");

        // 1. Navigate to the Google Form
        driver.get(
                "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");

        // Initialize WebDriverWait for reliable element interaction
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        System.out.println("WebDriverWait initialized with 10 seconds timeout");

        // 2. Fill in the name
        WebElement nameInput = wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.xpath("//div[contains(@class,'Qr7Oae')]//input[@type='text']")));
        Wrappers.sendKeys(nameInput, "Crio Learner");
        System.out.println("Name field filled with 'Crio Learner'");

        // 3. Fill in "Why are you practicing Automation?" with current epoch time
        long epoch = System.currentTimeMillis() / 1000;
        WebElement practiceReason = driver.findElement(By.xpath("//textarea[@aria-label='Your answer']"));
        Wrappers.sendKeys(practiceReason, "I want to be the best QA Engineer! " + epoch);
        System.out.println("Practice reason filled with epoch time: " + epoch);

        // 4. Select "0 - 2" for "How much experience do you have in Automation Testing?"
        WebElement experienceRadio = driver.findElement(By.xpath("//div[@aria-label='0 - 2']"));
        Wrappers.click(experienceRadio);
        System.out.println("Selected '0 - 2' experience option");

        // 5. Select "Java", "Selenium", and "TestNG"
        Wrappers.click(driver.findElement(By.xpath("//div[@aria-label='Java']")));
        Wrappers.click(driver.findElement(By.xpath("//div[@aria-label='Selenium']")));
        Wrappers.click(driver.findElement(By.xpath("//div[@aria-label='TestNG']")));
        System.out.println("Selected Java, Selenium, and TestNG options");

        // 6. Select how to be addressed from the dropdown
        Wrappers.click(driver.findElement(By.xpath("//div[@role='listbox']")));
        // Wait for dropdown options to be visible and click "Mr"
        WebElement mrOption = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='option' and @data-value='Mr']")));
        Wrappers.click(mrOption);
        System.out.println("Selected 'Mr' from dropdown");

        // 7. Provide the current date minus 7 days
        LocalDate date = LocalDate.now().minusDays(7);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String formattedDate = date.format(formatter);
        WebElement dateInput = driver.findElement(By.xpath("//input[@type='date']"));
        Wrappers.sendKeys(dateInput, formattedDate);
        System.out.println("Date filled: " + formattedDate);

        // 8. Provide the time 07:30
        WebElement hourInput = driver.findElement(By.xpath("//input[@aria-label='Hour']"));
        Wrappers.sendKeys(hourInput, "07");
        WebElement minuteInput = driver.findElement(By.xpath("//input[@aria-label='Minute']"));
        Wrappers.sendKeys(minuteInput, "30");
        System.out.println("Time filled: 07:30");

        // 9. Submit the form
        WebElement submitButton = driver.findElement(By.xpath("//span[text()='Submit']"));
        Wrappers.click(submitButton);
        System.out.println("Form submitted");

        // 10. Verify the submission message and print it
        WebElement confirmationMessage = wait
                .until(ExpectedConditions.visibilityOfElementLocated(By.className("vHW8K")));
        String messageText = confirmationMessage.getText();
        System.out.println("Confirmation message: " + messageText);

        // Assert that the message is correct
        assert messageText.contains("Your response has been recorded")
                || messageText.contains("Thanks for your response");

        System.out.println("End Test case: testCase01");
    }

    /*
     * Do not change the provided methods unless necessary, they will help in
     * automation and assessment
     */
    @BeforeTest
    public void startBrowser() {
        System.out.println("Starting Chrome browser for testing");
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);
        Wrappers.setDriver(driver);

        driver.manage().window().maximize();
        System.out.println("Browser started and maximized");
    }

    @AfterTest
    public void endTest() {
        System.out.println("Closing browser and ending test");
        if (driver != null) {
            driver.close();
            driver.quit();
        }
        System.out.println("Browser closed successfully");
    }
}