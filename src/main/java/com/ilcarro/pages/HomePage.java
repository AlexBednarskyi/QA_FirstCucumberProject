package com.ilcarro.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private static final String BASE_URL = "https://ilcarro-v1.netlify.app";

    public HomePage(WebDriver driver) {
        super(driver);
    }

    // открыть главную страницу
    public void openHomePage() {
        driver.get(BASE_URL);
    }

    // клик по ссылке Login в хедере
    public void clickLoginLink() {
        click(By.cssSelector("[href='/login']"));
    }

    // клик по ссылке Let the car work (переход к добавлению авто)
    public void clickLetCarWork() {
        click(By.cssSelector("[href='/car']"));
    }

    // Проверка, что хедер с логотипом отображается (опционально)
    public boolean isHeaderPresent() {
        return isElementPresent(By.cssSelector("a[href='/']"));
    }
}
