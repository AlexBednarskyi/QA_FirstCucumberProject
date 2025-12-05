package com.ilcarro.stepDefinitions;

import com.ilcarro.pages.HomePage;
import com.ilcarro.pages.LoginPages;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import static com.ilcarro.pages.BasePage.driver;

public class LoginSteps {

    @And("User clicks on Login link")
    public void user_clicks_on_Login_link(){
        new HomePage(driver).clickOnLoginLink();

    }
    @And("User enters valid data")
    public void user_enters_valid_data(){
        new LoginPages(driver).enterData("test222@gmail.com","Test12345!");

    }
    @And("User clicks on Yalla button")
    public void user_clicks_on_Yalla_button(){
        new LoginPages(driver).clickOnYallaButton();

    }
    @Then("User verifies Success message is displayed")
    public void verify_Success_message(){
        new LoginPages(driver).isSuccessTextPresent("You are logged in success");

    }
}
