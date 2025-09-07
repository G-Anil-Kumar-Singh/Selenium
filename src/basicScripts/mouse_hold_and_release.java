package basicScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class mouse_hold_and_release {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	Actions act = new Actions(driver);
	driver.navigate().to("https://demoapps.qspiders.com/ui/clickHold?sublist=0");
	Thread.sleep(2000);
	WebElement element = driver.findElement(By.id("circle"));
	act.clickAndHold(element).perform();
	Thread.sleep(2000);
	act.release(element).release();
	
	
	
}
}
