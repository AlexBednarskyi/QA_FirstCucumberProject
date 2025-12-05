package com.ilcarro.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPages extends BasePage{
    public LoginPages(WebDriver driver) {
        super(driver);
    }
@       FindBy(xpath = "//input[@name='username']")
    WebElement emailInput;
        @FindBy(xpath = "//input[@name='password']")
    WebElement passwordInput;

    public LoginPages enterData(String email, String password) {

        type(emailInput,email);
        type(passwordInput,password);

        return this;
    }
@FindBy(css = "button[type='submit']")
WebElement yallaButton;
    public LoginPages clickOnYallaButton() {
        click(yallaButton);
        return this;
    }
@FindBy(css = "div[class='modal-content'] h3")
WebElement successMessage;
    public LoginPages isSuccessTextPresent(String message) {
assert successMessage.getText().contains(message);
        return this;
    }
}
