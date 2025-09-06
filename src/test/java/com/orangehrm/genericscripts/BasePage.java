package com.orangehrm.genericscripts;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.orangehrm.pageobjects.DashBoardObjects;
import com.orangehrm.pageobjects.LoginPageObjects;
import com.orangehrm.pageobjects.PIMPageObjects;

import come.orangehrm.utilities.ReadPropertyFile;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BasePage implements I_ApplicationConstands {
	public static WebDriver driver;
	LoginPageObjects lp;
	DashBoardObjects db;
	PIMPageObjects pim;
	@BeforeClass
	@Parameters("browserName")
	public void initBrowser(String browserName)
	{
		WebDriverManager.chromedriver().setup();
		WebDriverManager.firefoxdriver().setup();
		WebDriverManager.edgedriver().setup();
		switch (browserName.trim().toLowerCase())
		{
		case "chrome":driver = new ChromeDriver();
			break;
		case "fire":driver = new FirefoxDriver();
		break;
		case "edge":driver = new EdgeDriver();
		break;

		default:
			break;
		}
		
	}
	
	
	
	@BeforeMethod
	public void launchApplication() throws Exception
	{
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		lp = new LoginPageObjects(driver);
		db = new DashBoardObjects(driver);
		pim = new PIMPageObjects(driver);
		login();
	}
	
	@AfterMethod
	public void logout()
	{
		db.profileMenu();
		db.logoutOption();
	}
	
	
	@AfterClass
	public void closeBrowser()
	{
		driver.quit();
	}
	
	public void login() throws Exception
	{
		String usn = ReadPropertyFile.readData("testusn");
		String psw = ReadPropertyFile.readData("testpwd");
		
		lp.enterUsn(usn);
		lp.enterPsw(psw);
		lp.clickLoginBtn();
	}
	
	

}
