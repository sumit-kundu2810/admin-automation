package com.admin.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.admin.base.BaseTest;
import com.admin.pages.LoginPage;
import com.admin.pages.DashboardPage;
import com.admin.utils.ConfigReader;

public class DashboardTest extends BaseTest {

    @Test
    public void verifyDashboardLoad() {

        // ===== LOGIN FIRST =====

    	LoginPage login = new LoginPage(driver);

    	login.enterUsername(ConfigReader.getProperty("username"));
    	login.enterPassword(ConfigReader.getProperty("password"));
    	login.clickLogin();

        // ===== DASHBOARD VALIDATION =====
        DashboardPage dashboard = new DashboardPage(driver);

        Assert.assertTrue(
            dashboard.isDashboardVisible(),
            "Dashboard is not visible"
        );

        System.out.println("Dashboard loaded successfully");
        
    }
}