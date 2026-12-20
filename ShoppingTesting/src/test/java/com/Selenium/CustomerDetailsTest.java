package com.Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CustomerDetailsTest extends BaseTest {
	 @Test(priority = 1)
	    public void enterCustomerName() {

	        WebElement name = driver.findElement(By.cssSelector("input[name='name']"));name.sendKeys("Lisa Deol");

	        Assert.assertEquals(name.getAttribute("value"), "Lisa Deol");

	        System.out.println("Customer name entered");
	    }

	    @Test(priority = 2)
	    public void enterCustomerEmail() {

	        WebElement email = driver.findElement(By.cssSelector("input[name='email']"));email.sendKeys("lisa@gmail.com");

	        Assert.assertEquals(email.getAttribute("value"), "lisa@gmail.com");

	        System.out.println("Customer email entered");
	    }

	    @Test(priority = 3)
	    public void enterCustomerPhone() {

	        WebElement phone = driver.findElement(By.cssSelector("input[name='phone']"));phone.sendKeys("9876543210");

	        Assert.assertEquals(phone.getAttribute("value"), "9876543210");

	        System.out.println("Customer phone entered");
	    }

	    @Test(priority = 4)
	    public void enterCustomerMessage() {

	        driver.findElement(By.cssSelector("textarea[name='message']")).sendKeys("I want to know about my order.");

	        System.out.println("Customer message entered");
	    }

	    @Test(priority = 5)
	    public void submitCustomerDetails() {

	        driver.findElement(By.cssSelector("input[name='name']")).sendKeys("Lisa Deol");

	        driver.findElement(By.cssSelector("input[name='email']")).sendKeys("lisa@gmail.com");

	        driver.findElement(By.cssSelector("input[name='phone']")).sendKeys("9876543210");

	        driver.findElement(By.cssSelector("textarea[name='message']")).sendKeys("Order enquiry");

	        driver.findElement(By.xpath("//button[text()='Submit Details']")).click();

	        String message = driver.findElement(By.id("formMessage")).getText();

	        Assert.assertEquals(message, "Customer details submitted successfully!");

	        System.out.println("Customer details submitted");
	    }

	    // BUG03: Name field accepts empty input
	    @Test(priority = 6)
	    public void verifyEmptyName() {

	        WebElement name = driver.findElement(By.cssSelector("input[name='name']"));

	        boolean isRequired =name.getAttribute("required") != null;

	        Assert.assertTrue(isRequired,"BUG03: Name field accepts empty input!");

	        System.out.println("Name validation verified");
	    }
	}