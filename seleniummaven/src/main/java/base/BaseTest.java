package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ConfigReader;
import utils.ExcelUtil;

public class BaseTest {

    protected WebDriver driver;

    @BeforeClass
    public void setup() throws Exception {

        // Load config file
        ConfigReader.loadConfig();
        String url = ConfigReader.getProperty("url");
        String browser = ConfigReader.getProperty("browser");

        System.out.println("Running on browser: " + browser);

        // UPDATED EXCEL PATH (THIS IS THE MAIN CHANGE)
        String excelPath = System.getProperty("user.dir") 
                + "/src/test/resources/TestData.xlsx";

        ExcelUtil.loadExcel(excelPath, "MobileData");

        // Browser launch
        if (browser.equalsIgnoreCase("chrome")) {

            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            System.out.println("Chrome launched");

        } else if (browser.equalsIgnoreCase("edge")) {

            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
            System.out.println("Edge launched");

        } else {
            throw new RuntimeException("Invalid browser in config.properties");
        }

        driver.manage().window().maximize();
        driver.get(url);
    }

    @AfterClass
    public void tearDown() {

        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed");
        }
    }
}
