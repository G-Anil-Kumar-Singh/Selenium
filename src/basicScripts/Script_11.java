package basicScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script_11 {
public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	driver.get("file:///C:/Users/Windows10/OneDrive/Desktop/BasePage.html");
	WebElement checkbox = driver.findElement(By.xpath("//input[@type='checkbox']"));
	if(checkbox.isDisplayed()) 
	{
		System.out.println("The Element is Displayed");
		if(checkbox.isEnabled())
		{
			System.out.println("The Element is Enabled");
			if(checkbox.isSelected()) 
			{
				System.out.println("The Element is Selected");
			}
			else 
			{
				System.out.println("The Element is not Selected");
			}
		}
		else 
		{
			System.out.println("The Element is not enabled");
		}
	}
	
	else
	{
		System.out.println("The Element is not Displayed");
	}
	driver.quit();
}
}
