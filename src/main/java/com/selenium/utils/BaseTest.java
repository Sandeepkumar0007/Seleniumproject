package com.selenium.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;

/**
 * BaseTest - All test classes extend this.
 * Handles WebDriver setup/teardown automatically.
 */
public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;

    // ✅ Change this to "firefox" if you prefer Firefox
    private static final String BROWSER = "chrome";
    private static final int TIMEOUT_SECONDS = 10;

    @BeforeMethod
    public void setUp() {
        System.out.println("🚀 Setting up browser: " + BROWSER);

        if (BROWSER.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            // Uncomment below line to run in headless mode (no browser window)
           //  options.addArguments("--headless");
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            driver = new ChromeDriver(options);
        }

        wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT_SECONDS));
        System.out.println("✅ Browser launched successfully");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            System.out.println("🔒 Closing browser...");
            driver.quit();
        }
    }

    /**
     * Takes a screenshot and saves it to /screenshots folder
     */
    protected void takeScreenshot(String testName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String path = "screenshots/" + testName + "_" + timestamp + ".png";
            File dest = new File(path);
            dest.getParentFile().mkdirs();
            FileUtils.copyFile(src, dest);
            System.out.println("📸 Screenshot saved: " + path);
        } catch (IOException e) {
            System.out.println("❌ Could not take screenshot: " + e.getMessage());
        }
    }

    /**
     * Pauses execution for given seconds (use sparingly — prefer explicit waits)
     */
    protected void sleep(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
