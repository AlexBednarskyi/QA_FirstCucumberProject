package com.ilcarro.stepDefinitions;

import com.ilcarro.pages.HomePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static com.ilcarro.pages.BasePage.driver;

public class HomePageSteps {

    @Given("User launches Chrome browser")
    public void user_launches_Chrome_browser(){
        new HomePage(driver).launchBrowser();

    }
    @When("User opens HomePage")
    public void user_opens_HomePage(){
        new HomePage(driver).openURL();

    }
    @Then("User verify HomePage title is displayed")
    public void user_verify_HomePage_title_is_displayed(){
        new HomePage(driver).isHomePageTitleDisplayed();

    }
    @And("User quites browser")
    public void  user_quites_browser(){
        new HomePage(driver).tearDown();
    }
}
