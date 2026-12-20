package com.Selenium;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest{
	@Test(priority = 1)
    public void verifyTitle() {

        String title = driver.getTitle();

        Assert.assertTrue(title.contains("EasyShop"),"Incorrect website title"
        );

        System.out.println("Website title verified");
    }

    @Test(priority = 2)
    public void verifyURL() {

        String url = driver.getCurrentUrl();

        Assert.assertTrue(url.contains("shopping.html"),"Incorrect website URL"
        );

        System.out.println("Website URL verified");
    }

    @Test(priority = 3)
    public void verifyProductSection() {

        boolean displayed = driver.findElement(By.id("products")).isDisplayed();

        Assert.assertTrue(displayed);

        System.out.println("Product section verified");
    }

    @Test(priority = 4)
    public void verifyCartSection() {

        boolean displayed = driver.findElement(By.id("cart")).isDisplayed();

        Assert.assertTrue(displayed);

        System.out.println("Cart section verified");
    }

    @Test(priority = 5)
    public void verifyContactSection() {

        boolean displayed = driver.findElement(By.id("contact")).isDisplayed();

        Assert.assertTrue(displayed);

        System.out.println("Contact section verified");
    }
}
