package com.admin.tests;

import org.testng.annotations.Test;
import com.admin.base.BaseTest;
import com.admin.pages.LoginPage;

public class AdminLoginTest extends BaseTest {

    @Test
    public void adminLogin() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername("admin");
        loginPage.enterPassword("password");
        loginPage.clickLogin();
    }
}