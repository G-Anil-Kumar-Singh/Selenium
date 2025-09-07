package basicScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.server.handler.WebDriverHandler;

public class Script_10 
{
	public static void main(String[] args) 
	{
		System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/Windows10/OneDrive/Desktop/BasePage.html");
	WebElement checkbox =	driver.findElement(By.xpath("//input[@type='checkbox']"));
		
	if (checkbox.isDisplayed())
		{
			System.out.println("The Element is displayed");
			if(checkbox.isEnabled())
			{
				System.out.println("The element is enabled");
				
				if (checkbox.isSelected()) 
				{
					System.out.println(" The element is selected");
				}
				else
				{
					System.out.println("The element is not selected");
				}
				
				}
				else 
				{
					System.out.println("The element is disabled");
				}
				
			}
			else
			{
				System.out.println("The Element is not displayed");
			}
		}
	
	
	
	}


