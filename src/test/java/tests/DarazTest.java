package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductPage;
import pages.SearchResultPage;

public class DarazTest extends BaseTest {

    @Test
    public void testDarazAutomation() {


        HomePage home = new HomePage(driver);
        home.searchProduct("electronics");


        SearchResultPage result =
                new SearchResultPage(driver);

        result.applyPriceFilter();

        int count = result.getProductCount();

        System.out.println("Total Products: " + count);


        Assert.assertTrue(count > 0,
                "No products found!");

        result.openFirstProduct();


        ProductPage product =
                new ProductPage(driver);

        boolean freeShip =
                product.isFreeShippingAvailable();

        System.out.println("Free Shipping: " + freeShip);


    }
}
