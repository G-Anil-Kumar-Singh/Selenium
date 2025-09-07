package basicScripts;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot_element {
public static void main(String[] args) throws IOException {
	System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	driver.navigate().to("https://www.fb.com");
	WebElement element = driver.findElement(By.xpath("//a[.='Create new account']"));
	TakesScreenshot ts =(TakesScreenshot)driver;
	File temp=element.getScreenshotAs(OutputType.FILE);
	File perm=new File("./Screenshot/element.png");
	FileHandler.copy(temp,perm);
	
	
}
}
