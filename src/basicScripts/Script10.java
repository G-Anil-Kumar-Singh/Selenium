package basicScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script10 {
public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver","./softwares/chromedriver.exe");
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");
	driver.findElement(By.xpath("//input[@id='email']")).sendKeys("admin"); //xpath by attribute
	driver.findElement(By.xpath("//input[@type='password' and @name='pass']")).sendKeys("adinhfjf"); //xpath by multiple attribute
	driver.findElement(By.xpath("//button[text()='Log in']")).click(); //xpath by text() function
}
}
