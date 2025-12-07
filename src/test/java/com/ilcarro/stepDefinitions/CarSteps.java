package com.ilcarro.stepDefinitions;

import com.ilcarro.pages.CarPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.junit.Assert;   // ← JUnit, а не TestNG

public class CarSteps {

    private final WebDriver driver;
    private final CarPage carPage;

    public CarSteps() {
        // берем драйвер, который создаётся в HomePageSteps
        this.driver = Hooks.driver;
        this.carPage = new CarPage(driver);
    }

    @When("user opens Add car form")
    public void user_opens_add_car_form() {
        carPage.openAddCarForm();
    }

    @And("user fills Add car form with valid data")
    public void user_fills_add_car_form_with_valid_data() {

        String uniqueSerial = "SN-" + System.currentTimeMillis();

        carPage.fillCarForm(
                "Toyota",           // manufacture
                "Corolla",          // model
                "2020",             // year
                "5",                // seats
                "C",                // class
                uniqueSerial,       // serialNumber
                "50",               // price
                "Nice family car",  // about
                "Tel Aviv"          // pickUp place
        );
    }

    @And("user submits car form")
    public void user_submits_car_form() {
        carPage.submitForm();
    }

    @Then("new car appears in the list")
    public void new_car_appears_in_the_list() {
        Assert.assertTrue(
                "Ожидали, что автомобиль будет добавлен",
                carPage.isCarAdded()
        );
    }
}
