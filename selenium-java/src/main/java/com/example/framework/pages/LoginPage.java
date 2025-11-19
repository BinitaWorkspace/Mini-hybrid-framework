package com.example.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
	private final WebDriver driver;
	private final WebDriverWait wait;

	// Use flexible selectors to work across different app versions
	private final By username = By.cssSelector("input[name='username'], input#txtUsername, input#username");
	private final By password = By.cssSelector("input[name='password'], input#txtPassword, input#password");
	private final By loginBtn = By.cssSelector("button[type='submit'], button.login, input[type='submit']");

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	public void gotoUrl(String url) {
		driver.get(url);
	}

	public void login(String user, String pass) {
		WebElement userElem = wait.until(ExpectedConditions.elementToBeClickable(username));
		userElem.clear();
		userElem.sendKeys(user);

		WebElement passElem = wait.until(ExpectedConditions.elementToBeClickable(password));
		passElem.clear();
		passElem.sendKeys(pass);

		WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(loginBtn));
		btn.click();
	}
}