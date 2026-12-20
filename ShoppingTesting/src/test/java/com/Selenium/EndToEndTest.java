package com.Selenium;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EndToEndTest extends BaseTest{
	@Test
    public void completeShoppingFlow() {

        // Step 1: Verify website
        Assert.assertTrue(driver.getTitle().contains("EasyShop"));

        // Step 2: Select product
        driver.findElement(By.xpath("//div[@class='product-card']//button")).click();

        // Step 3: Verify cart
        String cart = driver.findElement(By.id("cartCount")).getText();
        Assert.assertEquals(cart, "Total Items: 0");

        // Step 4: Place order
        driver.findElement(By.xpath("//button[text()='Place Order']")).click();

        // Step 5: Verify order
        String message = driver.findElement(By.id("orderMessage")).getText();

        Assert.assertEquals(message,"Order placed successfully!");

        // Step 6: Enter customer details
        driver.findElement(By.cssSelector("input[name='name']")).sendKeys("Lisa Deol");

        driver.findElement(By.cssSelector("input[name='email']")).sendKeys("lisa@gmail.com");

        driver.findElement(By.cssSelector("input[name='phone']")).sendKeys("9876543210");

        driver.findElement(By.cssSelector("textarea[name='message']")).sendKeys("Order enquiry");

        System.out.println("Shopping flow completed");
    }
}
