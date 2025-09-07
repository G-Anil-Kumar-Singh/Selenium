package basicScripts;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class LaunchEmptyBrowsersChrome_Firefox {

	public static void main(String[] args) {
		
		String key1="webdriver.chrome.driver";
		String value1="./softwares/chromedriver.exe";
		System.setProperty(key1, value1);
		ChromeDriver driver=new ChromeDriver();
		
		String key2="webdriver.gecko.driver";
		String value2="./softwares/geckodriver.exe";
		System.setProperty(key2, value2);
		FirefoxDriver driver1=new FirefoxDriver();
		
		

	}

}
