
//wrong Program
//wrong Program
//wrong Program
//wrong Program
package basicScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login_FB_using_className {
public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.facebook.com");
	driver.findElement(By.className("inputtext _55r1 _6luy")).sendKeys("admin");
	driver.findElement(By.className("inputtext _55r1 _6luy _9npi")).sendKeys("admin@123");
	driver.findElement(By.className("_42ft _4jy0 _6lth _4jy6 _4jy1 selected _51sy")).click();
}
}
//wrong Program
//wrong Program
//wrong Program
//wrong Program
