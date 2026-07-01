package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

/**
 * Base class for all Selenium UI tests.
 * Handles WebDriver setup/teardown and provides a reusable
 * screenshot method that every test uses as execution proof.
 */
public class BaseTest {

    protected WebDriver driver;
    private static final String SCREENSHOT_DIR = "screenshots";

    @BeforeEach
    public void setUp() {
        // Automatically downloads and configures the correct ChromeDriver version
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        // Uncomment the line below to run without opening a visible browser window
        // options.addArguments("--headless=new");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Make sure the screenshots folder exists
        new File(SCREENSHOT_DIR).mkdirs();
    }

    @AfterEach
    public void tearDown(TestInfo testInfo) {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Takes a screenshot and saves it into /screenshots with a descriptive name.
     * Called at key verification points in each test as execution proof.
     */
    protected void takeScreenshot(String stepName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path dest = Paths.get(SCREENSHOT_DIR, stepName + ".png");
            Files.copy(src.toPath(), dest, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Screenshot saved: " + dest.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("Failed to save screenshot for " + stepName + ": " + e.getMessage());
        }
    }
}
