package basicScripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script_Checkbox {
public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	driver.navigate().to("file:///C:/Users/Windows10/OneDrive/Desktop/checkbox.html");
	List<WebElement> checkbox = driver.findElements(By.xpath("//input"));
	int count = checkbox.size();
	for (int i=0;i<=count-1;i++)
	{
		WebElement box = checkbox.get(i);
		box.click();
	}
	driver.quit();
}
}
