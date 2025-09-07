package basicScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Automating_Jio_website {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.chrome.driver","./softwares/chromedriver.exe");
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.jio.com/");
	Thread.sleep(2000);
	driver.findElement(By.linkText("Mobile")).click();
	driver.findElement(By.linkText("Recharge")).click();
	driver.findElement(By.id("submitNumber")).sendKeys("6361859354");
	driver.findElement(By.className("j-button j-button-size__medium primary"));
}
}
