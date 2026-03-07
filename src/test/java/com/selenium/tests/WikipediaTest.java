package com.selenium.tests;

import com.selenium.utils.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

/**
 * TEST 2: Wikipedia Automation
 * Demonstrates:
 * - Navigation
 * - Finding elements by different locators
 * - JavaScript Executor
 * - Actions class (hover)
 * - Getting text from elements
 */
public class WikipediaTest extends BaseTest {

    @Test(description = "Search on Wikipedia and read article")
    public void testWikipediaSearch() {
        System.out.println("▶ Running: Wikipedia Search Test");

        // Step 1: Open Wikipedia
        driver.get("https://en.wikipedia.org");
        Assert.assertTrue(driver.getTitle().contains("Wikipedia"), "Should be on Wikipedia");
        System.out.println("✅ Opened Wikipedia - Title: " + driver.getTitle());

        // Step 2: Find search input and search for "Selenium"
        WebElement searchInput = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("searchInput"))
        );
        searchInput.clear();
        searchInput.sendKeys("Selenium (software)");
        System.out.println("✅ Typed search term");

        // Step 3: Click the search button
        WebElement searchBtn = driver.findElement(By.id("searchButton"));
        searchBtn.click();
        System.out.println("✅ Clicked search button");

        // Step 4: Wait for article to load
        wait.until(ExpectedConditions.titleContains("Selenium"));

        // Step 5: Get article heading
        WebElement heading = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("firstHeading"))
        );
        String headingText = heading.getText();
        System.out.println("📰 Article heading: " + headingText);
        Assert.assertFalse(headingText.isEmpty(), "Heading should not be empty");

        // Step 6: Count number of links in the article
        List<WebElement> links = driver.findElements(By.cssSelector("#bodyContent a"));
        System.out.println("🔗 Found " + links.size() + " links in the article");
        Assert.assertTrue(links.size() > 10, "Article should have many links");

        // Step 7: Scroll down using JavaScript
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 500)");
        System.out.println("✅ Scrolled down the page");
        sleep(1);

        // Step 8: Scroll back to top
        js.executeScript("window.scrollTo(0, 0)");
        System.out.println("✅ Scrolled back to top");

        // Step 9: Take screenshot
        takeScreenshot("Wikipedia");

        System.out.println("✅ Wikipedia Test PASSED!");
    }

    @Test(description = "Verify Wikipedia navigation links")
    public void testWikipediaNavigation() {
        System.out.println("▶ Running: Wikipedia Navigation Test");

        driver.get("https://en.wikipedia.org");

        // Verify the main logo is present
        WebElement logo = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.cssSelector(".mw-logo"))
        );
        Assert.assertTrue(logo.isDisplayed(), "Wikipedia logo should be visible");
        System.out.println("✅ Wikipedia logo is visible");

        // Get current URL
        String currentUrl = driver.getCurrentUrl();
        System.out.println("🌐 Current URL: " + currentUrl);
        Assert.assertTrue(currentUrl.contains("wikipedia.org"), "URL should contain wikipedia.org");

        System.out.println("✅ Wikipedia Navigation Test PASSED!");
    }
}
