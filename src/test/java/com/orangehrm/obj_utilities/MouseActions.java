package com.orangehrm.obj_utilities;

import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;

public class MouseActions 
{
	public Actions mouseAction(WebDriver driver)
	{
		return new Actions(driver);
	}
	
	public void HandlingDropdown()
	{
		
	}
	
	public void JavaScriptExecutor(WebDriver driver)
	{
		JavascriptExecutor js =  (JavascriptExecutor)driver;
	}

}
