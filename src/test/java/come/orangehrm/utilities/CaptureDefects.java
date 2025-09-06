package come.orangehrm.utilities;

import java.io.File;
import java.io.IOException;
import java.util.logging.FileHandler;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.orangehrm.genericscripts.BasePage;
import com.orangehrm.genericscripts.I_ApplicationConstands;

public class CaptureDefects extends BasePage implements I_ApplicationConstands{
	
	public static void getDefect(String filename) throws IOException
	{
		TakesScreenshot ts=(TakesScreenshot)driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File perm = new File(screenShotPath+filename+" "+TimeStamp.CurrentTimeStamp()+".png");
		FileUtils.copyFile(temp, perm);
		
		
	}

}
