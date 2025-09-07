package basicScripts;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Facebok_Dropdown {
public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	driver.navigate().to("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
	WebElement dropdown = driver.findElement(By.xpath("//select[@id='options']"));
	dropdown.click();

	
	
	
	
	
}
}
