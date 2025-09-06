package com.orangehrm.obj_utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ScrollAction
{

	public static void scrollIntoElement(WebElement ele, WebDriver driver)
	{
		Objects_Utilities.javaScriptExecutor(driver).executeScript("arguments[0].scrollIntoView()", ele);
	}
	
	public static void scrollIntoElement(WebDriver driver, WebElement ele, int x, int y)
	{
		Objects_Utilities.javaScriptExecutor(driver).executeScript("window.scrollBy("+x+","+y+")");
	}
	
	public static void scrollIntoElement(WebDriver driver)
	{
		Objects_Utilities.javaScriptExecutor(driver).executeScript("window.scrollBy(0,document.body.scrollHeight)");
	}
	
	public static void scrollIntoElement(WebDriver driver)
	{
		Objects_Utilities.javaScriptExecutor(driver).executeScript("window.scrollBy(0,-document.body.scrollHeight)");
	}
	
	
	
}
