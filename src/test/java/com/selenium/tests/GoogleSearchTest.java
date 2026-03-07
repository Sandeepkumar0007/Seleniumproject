package com.selenium.tests;

import com.selenium.utils.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * TEST 1: Google Search Automation
 * - Opens Google
 * - Types a search query
 * - Verifies results appear
 */
public class GoogleSearchTest extends BaseTest {

    @Test(description = "Search on Google and verify results")
    public void testGoogleSearch() {
        System.out.println("▶ Running: Google Search Test");

        // Step 1: Open Google
        driver.get("https://www.google.com");
        System.out.println("✅ Opened Google");

        // Step 2: Accept cookies if dialog appears (for EU users)
        try {
            WebElement acceptBtn = driver.findElement(By.id("L2AGLb"));
            acceptBtn.click();
            System.out.println("✅ Accepted cookies");
        } catch (Exception e) {
            System.out.println("ℹ️  No cookie dialog found, continuing...");
        }

        // Step 3: Find the search box and type query
        WebElement searchBox = wait.until(
            ExpectedConditions.elementToBeClickable(By.name("q"))
        );
        searchBox.clear();
        searchBox.sendKeys("Selenium WebDriver tutorial");
        System.out.println("✅ Typed search query");

        // Step 4: Press Enter to search
        searchBox.sendKeys(Keys.RETURN);
        System.out.println("✅ Pressed Enter");

        // Step 5: Wait for results to load
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("search")));

        // Step 6: Verify page title contains our query
        String pageTitle = driver.getTitle();
        System.out.println("📄 Page Title: " + pageTitle);
        Assert.assertTrue(pageTitle.contains("Selenium"), 
            "Page title should contain 'Selenium'");

        // Step 7: Verify results are present
        int resultsCount = driver.findElements(By.cssSelector("div.g")).size();
        System.out.println("🔍 Found " + resultsCount + " search results");
        Assert.assertTrue(resultsCount > 0, "Should find at least one result");

        // Step 8: Take screenshot
        takeScreenshot("GoogleSearch");

        System.out.println("✅ Google Search Test PASSED!");
    }

    @Test(description = "Verify Google homepage title")
    public void testGoogleHomepageTitle() {
        System.out.println("▶ Running: Google Homepage Title Test");

        driver.get("https://www.google.com");

        String title = driver.getTitle();
        System.out.println("📄 Title: " + title);

        Assert.assertEquals(title, "Google", "Homepage title should be 'Google'");
        System.out.println("✅ Homepage Title Test PASSED!");
    }
}
