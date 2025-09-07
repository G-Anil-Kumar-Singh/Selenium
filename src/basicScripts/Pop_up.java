package basicScripts;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.server.handler.FindElement;

public class Pop_up {
public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	driver.get("https://demoapps.qspiders.com/ui/alert/prompt?sublist=1");
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	driver.findElement(By.xpath("//input[@type='checkbox'][1]")).click();
	driver.findElement(By.xpath("//button[.='Delete']")).click();
	Alert popup = driver.switchTo().alert();
	popup.sendKeys("delete this product");
	System.out.println(popup.getText());
	popup.accept();
}
}
