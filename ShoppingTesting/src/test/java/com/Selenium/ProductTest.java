package com.Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest{
	@Test(priority = 1)
    public void verifyProducts() {

        List<WebElement> products = driver.findElements(By.cssSelector(".product-card"));

        System.out.println("Total Products: " + products.size());

        Assert.assertTrue(products.size() > 0,"Products not displayed");
    }

    @Test(priority = 2)
    public void verifyProductNames() {

        List<WebElement> names = driver.findElements(By.cssSelector(".product-card h3"));

        for (WebElement product : names) {
            System.out.println("Product: " + product.getText());
        }

        Assert.assertEquals(names.size(), 4);
    }

    @Test(priority = 3)
    public void verifyProductImages() {

        List<WebElement> images = driver.findElements(By.cssSelector(".product-card img"));

        Assert.assertEquals(images.size(), 4);

        for (WebElement img : images) {
            Assert.assertTrue(img.isDisplayed());
            Assert.assertTrue(img.getAttribute("src").length() > 0);
        }

        System.out.println("Product images verified");
    }

    @Test(priority = 4)
    public void verifyAddToCartButtons() {

        List<WebElement> buttons = driver.findElements(By.xpath("//div[@class='product-card']//button"));

        Assert.assertEquals(buttons.size(), 4);

        System.out.println("Add to Cart buttons verified");
    }
}
