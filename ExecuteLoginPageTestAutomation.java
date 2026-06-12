package com.PracticeTest.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.PracticeTestPages.LoginPracticeTest;


import com.Helper.BrowserFactory;

public class ExecuteLoginPageTestAutomation {

    @Test
    public void CheckValidUser() {

        WebDriver driver = BrowserFactory.BrowserOptions("chrome", "https://practicetestautomation.com/practice-test-login/");

        LoginPracticeTest loginPage = PageFactory.initElements(driver, LoginPracticeTest.class);
        loginPage.login_PracticeTest("student", "Password123");

    }
}