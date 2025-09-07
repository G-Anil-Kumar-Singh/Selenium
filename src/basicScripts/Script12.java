package basicScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script12 {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
	driver.get("file:///C:/Users/Windows10/OneDrive/Desktop/BasePage.html"); 
	WebElement usn=driver.findElement(By.xpath("//input[@type='text'][1]"));
		WebElement psw=driver.findElement(By.xpath("//input[@type='text'][2]"));
		WebElement checkbox =driver.findElement(By.xpath("//input[@type='checkbox']"));
		WebElement radiobutton = driver.findElement(By.xpath("//input[@type='radio']"));
	WebElement url=driver.findElement(By.tagName("a"));
		usn.clear();
		psw.sendKeys("adfgh");
		checkbox.click();
		radiobutton.click();
		url.click(); 
		
		//Script12
		driver.get("file:///C:/Users/Windows10/OneDrive/Desktop/BasePage.html");
		String element_text = url.getText();
		System.out.println(element_text);
		
		//Script13
		/* driver.get("file:///C:/Users/Windows10/OneDrive/Desktop/BasePage.html");
		String tagname = checkbox.getTagName();
		System.out.println(tagname); */
	}

}
