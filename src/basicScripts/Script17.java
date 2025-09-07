package basicScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script17 {
public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver","./softwares/chromedriver.exe");
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.fb.com");
	WebElement login_button = driver.findElement(By.name("login"));
	String ff = login_button.getCssValue("font-family");
	String bc = login_button.getCssValue("background-color");
	System.out.println(ff);
	System.out.println(bc);
	driver.quit();
}
}
