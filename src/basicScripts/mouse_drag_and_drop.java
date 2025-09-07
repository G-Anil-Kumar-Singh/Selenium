package basicScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class mouse_drag_and_drop {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		Actions act = new Actions(driver);
		driver.navigate().to("https://demoapps.qspiders.com/ui/dragDrop/dragToCorrect?sublist=2");
		Thread.sleep(2000);
		WebElement MobileCharger = driver.findElement(By.xpath("//div[.='Mobile Charger']"));
		WebElement MobileCover = driver.findElement(By.xpath("//div[.='Mobile Cover']"));
		WebElement MobileAccessory = driver.findElement(By.xpath("//div[.='Mobile Accessories']"));
		act.dragAndDrop(MobileCover, MobileAccessory).perform();
		act.dragAndDrop(MobileCharger, MobileAccessory).perform();
		
	}

}
