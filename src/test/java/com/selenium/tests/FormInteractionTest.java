package com.selenium.tests;

import com.selenium.utils.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

/**
 * TEST 3: Form Interactions
 * Demonstrates:
 * - Filling text fields
 * - Handling dropdowns (Select class)
 * - Handling checkboxes & radio buttons
 * - Clicking buttons
 * Uses: https://the-internet.herokuapp.com (a free test site)
 */
public class FormInteractionTest extends BaseTest {

    private static final String BASE_URL = "https://the-internet.herokuapp.com";

    @Test(description = "Test dropdown selection")
    public void testDropdown() {
        System.out.println("▶ Running: Dropdown Test");

        driver.get(BASE_URL + "/dropdown");

        // Find the dropdown element
        WebElement dropdownElement = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.id("dropdown"))
        );

        Select dropdown = new Select(dropdownElement);

        // Verify default selected option
        System.out.println("Default option: " + dropdown.getFirstSelectedOption().getText());

        // Select by visible text
        dropdown.selectByVisibleText("Option 1");
        Assert.assertEquals(dropdown.getFirstSelectedOption().getText(), "Option 1");
        System.out.println("✅ Selected: Option 1");

        // Select by value
        dropdown.selectByValue("2");
        Assert.assertEquals(dropdown.getFirstSelectedOption().getText(), "Option 2");
        System.out.println("✅ Selected: Option 2");

        // Print all options
        List<WebElement> allOptions = dropdown.getOptions();
        System.out.println("📋 All dropdown options:");
        for (WebElement option : allOptions) {
            System.out.println("   - " + option.getText());
        }

        takeScreenshot("Dropdown");
        System.out.println("✅ Dropdown Test PASSED!");
    }

    @Test(description = "Test checkboxes")
    public void testCheckboxes() {
        System.out.println("▶ Running: Checkbox Test");

        driver.get(BASE_URL + "/checkboxes");

        List<WebElement> checkboxes = wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector("input[type='checkbox']"))
        );

        System.out.println("Found " + checkboxes.size() + " checkboxes");

        // Check the first checkbox if unchecked
        WebElement checkbox1 = checkboxes.get(0);
        if (!checkbox1.isSelected()) {
            checkbox1.click();
            System.out.println("✅ Checked checkbox 1");
        }
        Assert.assertTrue(checkbox1.isSelected(), "Checkbox 1 should be checked");

        // Uncheck the second checkbox if checked
        WebElement checkbox2 = checkboxes.get(1);
        if (checkbox2.isSelected()) {
            checkbox2.click();
            System.out.println("✅ Unchecked checkbox 2");
        }
        Assert.assertFalse(checkbox2.isSelected(), "Checkbox 2 should be unchecked");

        takeScreenshot("Checkboxes");
        System.out.println("✅ Checkbox Test PASSED!");
    }

    @Test(description = "Test login form")
    public void testLoginForm() {
        System.out.println("▶ Running: Login Form Test");

        driver.get(BASE_URL + "/login");

        // Enter username
        WebElement usernameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("username"))
        );
        usernameField.clear();
        usernameField.sendKeys("tomsmith");
        System.out.println("✅ Entered username");

        // Enter password
        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.clear();
        passwordField.sendKeys("SuperSecretPassword!");
        System.out.println("✅ Entered password");

        // Click login
        WebElement loginBtn = driver.findElement(By.cssSelector("button[type='submit']"));
        loginBtn.click();
        System.out.println("✅ Clicked login button");

        // Verify success message
        WebElement successMsg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("flash"))
        );
        String msgText = successMsg.getText();
        System.out.println("📢 Message: " + msgText);
        Assert.assertTrue(msgText.contains("You logged into a secure area!"),
            "Should see success message");

        takeScreenshot("LoginSuccess");
        System.out.println("✅ Login Form Test PASSED!");
    }
}
