package basicScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("file:///C:/Users/Windows10/OneDrive/Desktop/Dropdown.html");
	WebElement dropdown	=driver.findElement(By.id("skills"));
	Select S = new Select(dropdown);
	if(S.isMultiple())
	{
		System.out.println("It is multiselect dropdown");
		S.selectByIndex(3);
		S.selectByValue("i");
		S.selectByVisibleText("TESTNG");
		Thread.sleep(2000);
		//S.deselectAll();
		S.deselectByIndex(0);
		S.deselectByValue("k");
		S.deselectByVisibleText("TESTNG");
	}
	else 
	{
		System.out.println("It is not a multiselect dropdown");
	}
	driver.quit();
	}

}
