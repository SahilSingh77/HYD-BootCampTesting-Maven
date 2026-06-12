package com.Chase.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.Chase.Pages.LoginChaseTest;

import com.Helper.BrowserFactory;

public class ExecuteLoginPageChase {

    @Test
    public void CheckValidUser() {

        WebDriver driver = BrowserFactory.BrowserOptions("chrome", "https://www.chase.com/");

        LoginChaseTest loginPage = PageFactory.initElements(driver, LoginChaseTest.class);
        loginPage.login_Chase("Sahil", "Sahil123");

    }
}