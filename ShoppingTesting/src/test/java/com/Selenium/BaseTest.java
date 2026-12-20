package com.Selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("file:///D:/PROJECT/shopping.html");
    }
    @AfterMethod
    public void close() {

        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed");
        }
}
}
