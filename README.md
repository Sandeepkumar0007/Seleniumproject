# 🚀 Selenium Automation Project

A ready-to-run Selenium WebDriver project with TestNG, built for Eclipse (Maven).

---

## 📋 Prerequisites

Before running, make sure you have:

| Tool | Version | Download |
|------|---------|----------|
| Java JDK | 11 or higher | https://adoptium.net |
| Eclipse IDE | Latest | https://www.eclipse.org/downloads |
| Maven | Built into Eclipse | (no install needed) |
| Google Chrome | Latest | https://www.google.com/chrome |

> ✅ **No manual ChromeDriver download needed!** The project uses WebDriverManager to auto-download the right driver.

---

## 📂 Project Structure

```
SeleniumProject/
├── pom.xml                          ← Maven dependencies
├── src/
│   ├── main/java/com/selenium/
│   │   └── utils/
│   │       └── BaseTest.java        ← WebDriver setup/teardown
│   └── test/
│       ├── java/com/selenium/tests/
│       │   ├── GoogleSearchTest.java     ← Google search tests
│       │   ├── WikipediaTest.java        ← Wikipedia navigation tests
│       │   └── FormInteractionTest.java  ← Forms, dropdowns, checkboxes
│       └── resources/
│           └── testng.xml           ← Test suite configuration
└── screenshots/                     ← Auto-created when tests run
```

---

## 🔧 How to Import into Eclipse

1. **Open Eclipse**
2. Go to **File → Import**
3. Select **Maven → Existing Maven Projects** → Click Next
4. Browse to the `SeleniumProject` folder → Click Finish
5. Eclipse will automatically download all dependencies (takes 1-2 minutes)
6. Right-click the project → **Maven → Update Project**

---

## ▶️ How to Run Tests

### Option A: Run all tests
1. Right-click `testng.xml` → **Run As → TestNG Suite**

### Option B: Run a single test class
1. Open any test file (e.g., `GoogleSearchTest.java`)
2. Right-click → **Run As → TestNG Test**

### Option C: Run via Maven
1. Right-click `pom.xml` → **Run As → Maven test**

---

## 🧪 What Each Test Does

### GoogleSearchTest.java
| Test | What it does |
|------|-------------|
| `testGoogleSearch` | Opens Google, searches "Selenium WebDriver tutorial", verifies results |
| `testGoogleHomepageTitle` | Verifies Google homepage title is "Google" |

### WikipediaTest.java
| Test | What it does |
|------|-------------|
| `testWikipediaSearch` | Searches Wikipedia, reads article, scrolls page using JavaScript |
| `testWikipediaNavigation` | Verifies Wikipedia homepage loads correctly |

### FormInteractionTest.java
| Test | What it does |
|------|-------------|
| `testDropdown` | Selects options from a dropdown using Select class |
| `testCheckboxes` | Checks/unchecks checkboxes |
| `testLoginForm` | Fills and submits a login form, verifies success message |

---

## ⚙️ Configuration

### Change Browser
Open `BaseTest.java` and change:
```java
private static final String BROWSER = "chrome";  // change to "firefox"
```

### Run in Headless Mode (no browser window)
Open `BaseTest.java` and uncomment:
```java
// options.addArguments("--headless");
```

### Change Timeout
Open `BaseTest.java` and change:
```java
private static final int TIMEOUT_SECONDS = 10;
```

---

## 🐛 Troubleshooting

| Problem | Solution |
|---------|---------|
| `ChromeDriver not found` | WebDriverManager handles this automatically. Make sure you have internet access on first run. |
| `Tests fail immediately` | Check your Chrome is up to date |
| `Element not found` | Website UI may have changed. Check the locators in the test file. |
| `Maven errors` | Right-click project → Maven → Update Project |
| `TestNG not found` | Install TestNG plugin: Help → Eclipse Marketplace → search "TestNG" |

---

## 📦 Dependencies Used

- **Selenium Java 4.18** - Browser automation
- **WebDriverManager 5.7** - Auto driver management
- **TestNG 7.9** - Test framework
- **Apache Commons IO** - File utilities (screenshots)

---

Happy Testing! 🎉
