package basicScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Launch_firefox_locate_perform_action {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdrive.gecko.driver", "./softwares.geckodriver.exe");
		WebDriver driver=new FirefoxDriver();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.id("name")).sendKeys("abcde");
		driver.findElement(By.id("email")).sendKeys("efghi");
		driver.findElement(By.id("password")).sendKeys("hijkl");  
		drive
	}

}
