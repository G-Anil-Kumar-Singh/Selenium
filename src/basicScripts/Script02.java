//program to launch empty chrome browser, enter the facebook url, 
//fetch the title and close the browser after the 2 seconds


package basicScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script02 {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
        WebDriver	driver = new ChromeDriver();
        driver.get("https://www.fb.com");
        String title = driver.getTitle();
        System.out.println(title);
        Thread.sleep(2000); 
        driver.quit();

	}

}
