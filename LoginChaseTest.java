package com.Chase.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginChaseTest {
	WebDriver driver;

    public LoginChaseTest(WebDriver driver) {
        this.driver = driver;
    }

    @FindBy(id = "userId-text-input-field")
    WebElement Username;

    @FindBy(id = "password-text-input-field")
    WebElement password;

    @FindBy( id = "signin-button")
    WebElement submit;

    public void login_Chase(String uname, String pass) {

        Username.sendKeys(uname);
        password.sendKeys(pass);
        submit.click();
    }

}