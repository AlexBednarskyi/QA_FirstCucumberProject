package com.ilcarro.stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HomePageSteps {

    private WebDriver driver;

    @Given("User launches Chrome browser")
    public void user_launches_Chrome_browser() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // отдаём драйвер другим степам
        Hooks.driver = driver;
    }

    @When("User opens HomePage")
    public void user_opens_HomePage() {
        driver.get("https://ilcarro.web.app/search");
    }

    @And("User quites browser")
    public void user_quites_browser() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("user is on home page")
    public void user_is_on_home_page() {
        if (driver == null) {
            user_launches_Chrome_browser();
        }
        user_opens_HomePage();
    }
}
