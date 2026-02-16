package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {
    WebDriver driver;
    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    By freeShipping =
            By.xpath("//*[contains(text(),'Free Shipping')]");

    public boolean isFreeShippingAvailable() {

        return driver.findElements(freeShipping)
                .size() > 0;
    }
}
