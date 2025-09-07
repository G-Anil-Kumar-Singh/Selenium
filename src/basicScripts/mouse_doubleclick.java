package basicScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class mouse_doubleclick {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://demo.guru99.com/test/simple_context_menu.html");
		WebElement Button = driver.findElement(By.xpath("//button[@ondblclick='myFunction()']"));
		Actions act = new Actions(driver);
		act.doubleClick(Button).perform();
	}
}
