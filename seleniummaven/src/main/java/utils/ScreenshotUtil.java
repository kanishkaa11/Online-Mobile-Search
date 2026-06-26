package utils;
 
import java.io.File;
import org.openqa.selenium.*;
import org.apache.commons.io.FileUtils;
 
public class ScreenshotUtil {
 
    public static void takeScreenshot(WebDriver driver, String fileName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
 
            String path = System.getProperty("user.dir") + "/screenshots/";
            new File(path).mkdir();
 
            FileUtils.copyFile(src, new File(path + fileName + ".png"));
            System.out.println("Screenshot saved");
        } catch (Exception e) {
            System.out.println("Screenshot failed");
        }
    }
}