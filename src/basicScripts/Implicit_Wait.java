package basicScripts;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Implicit_Wait {
public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
	WebDriver driver= new ChromeDriver();
	driver.navigate().to("https://demoapps.qspiders.com/ui");
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	WebElement element =driver.findElement(By.xpath("//input[@name='name']"));
	element.sendKeys("sdfghj");
}
}
