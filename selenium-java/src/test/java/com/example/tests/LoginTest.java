package com.example.tests;

import com.example.framework.pages.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Updated for JDK 17 compatibility.
 */
public class LoginTest {
    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        loginPage = new LoginPage(driver);
    }

    @Test
    public void testLogin() {
        String baseUrl = System.getProperty("baseUrl", "https://opensource-demo.orangehrmlive.com");
        String user = System.getProperty("username", "testuser");
        String pass = System.getProperty("password", "P@ssw0rd");

        loginPage.gotoUrl(baseUrl + "/web/index.php/auth/login");
        loginPage.login(user, pass);

        // Basic assertion – replace with proper page object validation
        assertTrue(driver.getCurrentUrl().contains("dashboard"));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
