package com.PracticeTestPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPracticeTest {

    WebDriver driver;

    public LoginPracticeTest(WebDriver driver) {
        this.driver = driver;
    }

    @FindBy(xpath = "//input[@id='username']")
    WebElement Username;

    @FindBy(xpath = "//input[@id='password']")
    WebElement password;

    @FindBy(xpath = "//button[@id='submit']")
    WebElement submit;

    public void login_PracticeTest(String uname, String pass) {

        Username.sendKeys(uname);
        password.sendKeys(pass);
        submit.click();
    }
}