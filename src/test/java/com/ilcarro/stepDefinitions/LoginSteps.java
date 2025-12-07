package com.ilcarro.stepDefinitions;

import com.ilcarro.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginSteps {

    private final WebDriver driver;
    private final LoginPage loginPage;

    public LoginSteps() {
        this.driver = Hooks.driver;
        this.loginPage = new LoginPage(driver);
    }

    // универсальное ожидание элемента
    private void waitFor(By locator) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    @When("User clicks on Login link")
    public void user_clicks_on_Login_link() {

        // для отладки — смотрим, на какой странице мы вообще находимся
        System.out.println("Current URL: " + driver.getCurrentUrl());

        // более универсальный локатор:
        // <a ... href="...login..." > Log in / Login / LOG IN ...
        By loginLink = By.xpath(
                "//a[contains(@href,'login') and " +
                        "(contains(.,'Log in') or contains(.,'Login') or contains(.,'LOG IN'))]"
        );

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(loginLink));

        driver.findElement(loginLink).click();
    }

    @And("User enters valid data")
    public void user_enters_valid_data() {
        // сюда подставь реально рабочие логин/пароль
        loginPage.fillLoginForm("test@test.com", "Test1234$");
    }

    @And("User clicks on Yalla button")
    public void user_clicks_on_Yalla_button() {
        loginPage.clickYallaButton();
    }

    @Then("User verifies Success message is displayed")
    public void verify_Success_message() {
        By dialogTitle = By.cssSelector(".dialog-container h2, .dialog h2");
        waitFor(dialogTitle);

        String title = driver.findElement(dialogTitle).getText();
        Assert.assertEquals("Logged in success", title);
    }

    @And("user is logged in with valid credentials")
    public void user_is_logged_in_with_valid_credentials() {
        user_clicks_on_Login_link();
        user_enters_valid_data();
        user_clicks_on_Yalla_button();
    }
}
