package com.ProfileBrightest.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginProfileBrightestTest {

    WebDriver driver;

    public LoginProfileBrightestTest(WebDriver driver) {
        this.driver = driver;
    }

    @FindBy(xpath = "//input[@id='id_email']")
    WebElement Username;

    @FindBy(xpath = "//input[@id='id_email2']")
    WebElement ConfirmEmail;

    @FindBy(xpath = "//input[@id='id_password1']")
    WebElement password;

    @FindBy(xpath = "//input[@id='id_password2']")
    WebElement Confirmpassword;
    
    @FindBy(xpath = "/html/body/div[2]/div/div[1]/div/form/div[6]/div/input")
    WebElement Accept;

    @FindBy(xpath = "//*[@id=\"signup_form\"]/button")
    WebElement CreateAccount;

    public void login_BrightTest(String uname, String pass) {

        Username.sendKeys(uname);
        ConfirmEmail.sendKeys(uname);
        password.sendKeys(pass);
        Confirmpassword.sendKeys(pass);
        Accept.click();
        CreateAccount.click();
        
    }
}