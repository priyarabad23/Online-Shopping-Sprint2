package com.Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {
	 @Test(priority = 1)
	    public void addProductToCart() {

	       WebElement button = driver.findElement(By.xpath("//div[@class='product-card']//button"));button.click();

	        String message = driver.findElement(By.id("cartMessage")).getText();

	        Assert.assertTrue(message.contains("Laptop"));

	        System.out.println("Product added to cart");
	    }

	    @Test(priority = 2)
	    public void verifyCartCount() {

	        driver.findElement(By.xpath("//div[@class='product-card']//button")).click();

	        String count = driver.findElement(By.id("cartCount")).getText();

	        Assert.assertEquals(count, "Total Items: 1");

	        System.out.println("Cart count verified");
	    }

	    @Test(priority = 3)
	    public void placeOrder() {

	        driver.findElement(By.xpath("//div[@class='product-card']//button")).click();

	        driver.findElement(By.xpath("//button[text()='Place Order']")).click();

	        String message = driver.findElement(By.id("orderMessage")).getText();

	        Assert.assertEquals(message, "Order placed successfully!");

	        System.out.println("Order placed successfully");
	    }


	    // BUG02: Order placed with empty cart
	    @Test(priority = 4)
	    public void verifyEmptyCartOrder() {

	        driver.findElement(By.id("placeOrder")).click();

	        String message = driver.findElement(By.id("orderMessage")).getText();

	        Assert.assertTrue(message.toLowerCase().contains("add products"),"BUG02: Order placed with an empty cart!");

	        System.out.println("Empty cart validation verified");
	    }
	}