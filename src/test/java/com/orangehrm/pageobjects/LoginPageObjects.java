package com.orangehrm.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orangehrm.genericscripts.BasePage;

import come.orangehrm.utilities.PageInitializer;

public class LoginPageObjects extends PageInitializer {
	//Declaration
	@FindBy(name ="username")
	private WebElement username;
	@FindBy(name = "password")
	private WebElement password;
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement loginBtn;
	
	public LoginPageObjects(WebDriver driver)
	{
		super(driver);
	}
	
	public void enterUsn(String usn)
	{
		username.sendKeys(usn);
	}
	
	public void enterPsw(String psw)
	{
		password.sendKeys(psw);
	}
	
	public void clickLoginBtn()
	{
		loginBtn.click();
	}
	

}
