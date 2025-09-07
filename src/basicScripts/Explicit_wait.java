package basicScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Explicit_wait {
public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	driver.get("https://demoapps.qspiders.com/ui/progress?sublist=0");
	WebDriverWait ew=new WebDriverWait(driver, 10);
	ew.until(ExpectedConditions.titleContains("Synchronization"));
	String title = driver.getTitle();
	System.out.println(title);
	ew.until(ExpectedConditions.urlContains("progress"));
	String url = driver.getCurrentUrl();
	System.out.println(url);
	
	
}
}
