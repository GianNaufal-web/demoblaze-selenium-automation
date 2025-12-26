package com.gianuas.testing.automation.tests;

import org.testng.annotations.Test;
import com.gianuas.testing.automation.pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void TC_LOGIN_001_LoginValidUser() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.openLoginForm();
        Thread.sleep(2000);

        loginPage.login("giant", "123456");
        Thread.sleep(3000);
    }
}
