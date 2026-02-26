package com.admin.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class DashboardPage {

    WebDriver driver;
    WebDriverWait wait;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By dashboardHeader = By.xpath("//h1[contains(text(),'Admin Dashboard')]");

    public boolean isDashboardVisible() {
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(dashboardHeader)
        );
        return driver.findElement(dashboardHeader).isDisplayed();
    }
}