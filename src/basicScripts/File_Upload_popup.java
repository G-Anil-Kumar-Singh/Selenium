package basicScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class File_Upload_popup {
public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	driver.get("https://demoapps.qspiders.com/ui/fileUpload?sublist=0");
	WebElement upload = driver.findElement(By.id("resume"));
	upload.sendKeys("\"C:\\Users\\Windows10\\OneDrive\\Documents\\Manual Testing.pdf\"");
}
}
