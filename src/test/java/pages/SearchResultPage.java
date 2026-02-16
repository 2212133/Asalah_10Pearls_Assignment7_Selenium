package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;


import java.time.Duration;
import java.util.List;

public class SearchResultPage {

    WebDriver driver;
    WebDriverWait wait;

    public SearchResultPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    By minPrice = By.xpath("//input[@placeholder='Min']");
    By maxPrice = By.xpath("//input[@placeholder='Max']");

    By priceButton = By.xpath("//button[contains(@class,'ant-btn')]");

    By products = By.cssSelector("[data-qa-locator='product-item']");

    By firstProduct =
            By.cssSelector("[data-qa-locator='product-item'] a");

    public void applyPriceFilter() {

        wait.until(ExpectedConditions
                .visibilityOfElementLocated(minPrice));

        driver.findElement(minPrice).clear();
        driver.findElement(minPrice).sendKeys("500");

        driver.findElement(maxPrice).clear();
        driver.findElement(maxPrice).sendKeys("5000");

        wait.until(ExpectedConditions
                        .elementToBeClickable(priceButton))
                .click();
    }

    public int getProductCount() {

        wait.until(ExpectedConditions
                .visibilityOfElementLocated(products));

        List<WebElement> list =
                driver.findElements(products);

        return list.size();
    }

    public void openFirstProduct() {

        By productLink = By.cssSelector("[data-qa-locator='product-item'] a");


        wait.until(ExpectedConditions
                .numberOfElementsToBeMoreThan(productLink, 5));

        int attempts = 0;

        while (attempts < 3) {
            try {


                WebElement firstProduct =
                        wait.until(ExpectedConditions
                                .presenceOfElementLocated(productLink));


                ((JavascriptExecutor) driver)
                        .executeScript("arguments[0].scrollIntoView(true);", firstProduct);

                Thread.sleep(1000);

                ((JavascriptExecutor) driver)
                        .executeScript("arguments[0].click();", firstProduct);

                return;

            } catch (StaleElementReferenceException e) {
                attempts++;
                System.out.println("Retrying click... Attempt " + attempts);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        throw new RuntimeException("Failed to click product after retries");
    }


}
