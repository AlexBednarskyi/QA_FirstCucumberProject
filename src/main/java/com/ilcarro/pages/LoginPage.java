package com.ilcarro.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BasePage {

    private By loginLink = By.cssSelector("a[href^='/login']");
    private By emailInput = By.id("email");
    private By passwordInput = By.id("password");
    private By yallaButton = By.cssSelector("button[type='submit']");
    private By successMessage = By.cssSelector(".dialog-container h2, .dialog h2");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void clickLoginLink() {
        // ждём, пока линк станет кликабельным
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(loginLink));
        click(loginLink);
    }

    public void fillLoginForm(String email, String password) {
        type(emailInput, email);
        type(passwordInput, password);
    }

    public void clickYallaButton() {
        click(yallaButton);
    }

    public boolean isSuccessMessageDisplayed() {
        return isElementPresent(successMessage);
    }

    public By getLoginLinkLocator() {
        return loginLink;
    }
}
