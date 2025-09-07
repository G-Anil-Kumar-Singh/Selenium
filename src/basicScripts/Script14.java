package basicScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script14 {
public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	driver.get("file:///C:/Users/Windows10/OneDrive/Desktop/BasePage.html");
	WebElement checkbox = driver.findElement(By.xpath("//input[@type='checkbox']"));
	Point location = checkbox.getLocation();
	System.out.println(location);
	System.out.println(location.getX());
	System.out.println(location.getY());
	
}
}
