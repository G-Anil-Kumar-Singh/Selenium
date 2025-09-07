package basicScripts;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sroll_right_end {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	driver.navigate().to("https://demoapps.qspiders.com/ui/scroll/newTabHorizontal");
	Thread.sleep(2000);
	JavascriptExecutor js=(JavascriptExecutor) driver;
	js.executeScript("window.scrollBy(document.body.scrollWidth,0)");
	Thread.sleep(2000);
	js.executeScript("window.scrollBy(-document.body.scrollWidth,0)");
}
}
