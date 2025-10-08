import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class screenshot extends CC_mealPlan {

	public void getss(String nm, WebDriver driver) throws IOException {
		 //TakesScreenshot driver;
		 TakesScreenshot ts = (TakesScreenshot)driver;
		 File src = ts.getScreenshotAs(OutputType.FILE);
		 File des = new File("/Users/parameshwaran/Library/CloudStorage/OneDrive-MALLOWTECHNOLOGIESPRIVATELIMITED/Desktop/SelScreenshots/" + nm + ".png");
		 FileHandler.copy(src, des);
	}
}
