package basicScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Disabled_element_without_id {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.navigate().to("file:///C:/Users/Windows10/OneDrive/Desktop/disabled%20element.html");
    Thread.sleep(2000);
    WebElement element = driver.findElement(By.xpath("//input[@value='admin']"));
    JavascriptExecutor js=(JavascriptExecutor)driver;
    js.executeScript("arguments[0].value=''", element);
    Thread.sleep(2000);
    js.executeScript("arguments[0].value='user@gmail.com'", element);



}
}
