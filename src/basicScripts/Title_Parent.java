package basicScripts;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Title_Parent {
public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	driver.get("https://demoapps.qspiders.com/ui/browser/multipleTabs?sublist=3");
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	driver.findElement(By.xpath("//button[.='Shop Now']")).click();
	String parentTab = driver.getWindowHandle();
	 Set<String> alltab = driver.getWindowHandles();
	 
	for (String tabs:alltab) 
	{
		driver.switchTo().window(tabs);
		if (tabs.equals(parentTab)) {
			driver.close();
		}
	}
	
	
	
	
	
	
}
}
