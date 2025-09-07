package basicScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script06 {
public static void main(String[] args)
{
	System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
	WebDriver driver =new ChromeDriver();
	driver.get("file:///C:/Users/Windows10/OneDrive/Desktop/Facebook_link.html");
	driver.findElement(By.name("n1")).click();
}
}
