package com.ilcarro.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CarPage extends BasePage {

    private final By addCarLink = By.xpath(
            "//a[contains(@href,'car') and " +
                    "(contains(.,'Add car') or contains(.,'ADD CAR') or contains(.,'Let the car'))]"
    );

    private final By manufactureField   = By.id("manufacture");
    private final By modelField         = By.id("model");
    private final By yearField          = By.id("year");
    private final By seatsField         = By.id("seats");
    private final By classField         = By.id("class");
    private final By serialNumberField  = By.id("serialNumber");
    private final By priceField         = By.id("price");
    private final By aboutField         = By.id("about");
    private final By pickUpPlaceField   = By.id("pickUpPlace"); // при необходимости проверь id

    private final By submitButton       = By.cssSelector("button[type='submit']");

    private final By successDialogTitle =
            By.cssSelector(".dialog-container h2, .dialog h2");

    public CarPage(WebDriver driver) {
        super(driver);
    }


    public void openAddCarForm() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(addCarLink));
        click(addCarLink);
    }

    public void fillCarForm(String manufacture,
                            String model,
                            String year,
                            String seats,
                            String carClass,
                            String serialNumber,
                            String price,
                            String about,
                            String pickUpPlace) {

        type(manufactureField,  manufacture);
        type(modelField,        model);
        type(yearField,         year);
        type(seatsField,        seats);
        type(classField,        carClass);
        type(serialNumberField, serialNumber);
        type(priceField,        price);
        type(aboutField,        about);
        type(pickUpPlaceField,  pickUpPlace);
    }

    public void submitForm() {
        click(submitButton);
    }

    public boolean isCarAdded() {
        String title = getText(successDialogTitle);
        return title.contains("Car added") || title.contains("added");
    }
}
