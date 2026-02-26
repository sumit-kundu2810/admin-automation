package com.admin.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By usernameField = By.xpath("//input[@id='email']");   // change as per real page
    By passwordField = By.xpath("//input[@id='password']");   // change as per real page
    By loginButton   = By.xpath("//button[normalize-space()='Login']");      // change as per real page

    // Actions
    public void enterUsername(String username) {
        driver.findElement(By.xpath("//input[@id='email']")).sendKeys("sumit.kundu@antiersolutions.com");
    }

    public void enterPassword(String password) {
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Admin@123");
    }

    public void clickLogin() {
        driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
    }
}