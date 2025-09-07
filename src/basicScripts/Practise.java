package basicScripts;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Practise {
public static void main(String[] args) throws InterruptedException { 
	System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	driver.get("https://demoapps.qspiders.com/ui/progress?sublist=0");
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	driver.findElement(By.xpath("//a[.='With Element']")).click();
	WebElement element = driver.findElement(By.xpath("//input[@placeholder='Enter time in seconds']"));
	element.sendKeys("5");
	driver.findElement(By.xpath("//button[.='Start']")).click();
	WebElement dropdown = driver.findElement(By.xpath("(//select)[2]"));
	
	Select s=new Select(dropdown);
	s.selectByValue("yes");
	
	
	
	
	
	
	
	
	
	
}
}
