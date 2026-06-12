package com.EasyCalculation.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.EasyCalculationPages.LoginEasyCalculations;
import com.Helper.BrowserFactory;

public class ExecuteLoginPage {
	@Test
	public void validateUserExecution() {
		WebDriver driver = BrowserFactory.BrowserOptions("chrome", "https://www.login.hiox.com/login?referrer=easycalculation.com");
		LoginEasyCalculations loginPageEasyCal = PageFactory.initElements(driver, LoginEasyCalculations.class);
		loginPageEasyCal.login_EasyCal("8434546845", "Sahil2408$");
	}

}
