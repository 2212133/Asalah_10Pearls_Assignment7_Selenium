package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }
    By searchBox = By.id("q");
    By searchButton = By.className("search-box__button--1oH7");

    public void searchProduct(String text) {

        driver.findElement(searchBox).sendKeys(text);
        driver.findElement(searchButton).click();
    }
}
