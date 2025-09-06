package com.orangehrm.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orangehrm.genericscripts.BasePage;

import come.orangehrm.utilities.PageInitializer;

public class DashBoardObjects extends PageInitializer {
	
	@FindBy(className = "oxd-userdropdown-img")
	private WebElement profileMenu;
	@FindBy(xpath = "//a[.='Logout']")
	private WebElement logoutOption;
	@FindBy(xpath ="//span[.='PIM']")
	private WebElement PimBtn;
	
	
	public DashBoardObjects(WebDriver driver)
	{
		super(driver);
	}
	
	public void profileMenu()
	{
		profileMenu.click();
	}
	public void logoutOption()
	{
		logoutOption.click();
	}
	
	public void PimBtn()
	{
		PimBtn.click();
	}

}
