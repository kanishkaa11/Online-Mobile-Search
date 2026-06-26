package testcases;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import pages.HomePage;
import utils.ExcelUtil;
import utils.ScreenshotUtil;
import utils.AssertUtil;

import java.time.Duration;

public class MobileSearchTest extends BaseTest {

    @Test
    public void mobileSearchTest() {

        try {
            HomePage home = new HomePage(driver);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            // Read test data
            String searchText = ExcelUtil.getCellData(1, 0);

            // Wait for homepage
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("twotabsearchtextbox")));

            ScreenshotUtil.takeScreenshot(driver, "Homepage");

            // Search
            home.searchProduct(searchText);

            ScreenshotUtil.takeScreenshot(driver, "SearchResults");

            // Validate search
            String text = home.getResultText();
            System.out.println("Result Text: " + text);

            boolean searchValid = text.toLowerCase().contains("results");

            AssertUtil.assertTrue(
                    searchValid,
                    "Search results displayed",
                    "Search results NOT displayed"
            );

            // Extract data
            try {
                String range = text.split(" ")[0];

                String totalItems = text.substring(
                        text.indexOf("of") + 3,
                        text.indexOf("results")).trim();

                System.out.println("Range: " + range);
                System.out.println("Total Items: " + totalItems);

            } catch (Exception e) {
                System.out.println("Result format changed");
            }

            // Sort
            home.selectNewest();

            ScreenshotUtil.takeScreenshot(driver, "SortedResults");

            // Validate selection
            String selected = home.getSelectedOption();
            System.out.println("Selected Option: " + selected);

            AssertUtil.assertEquals(
                    selected,
                    "Newest Arrivals",
                    "Sort option validation"
            );

            // Validate dropdown option
            boolean dropdownValid = home.isNewestArrivalsPresent();

            AssertUtil.assertTrue(
                    dropdownValid,
                    "Newest Arrivals present in dropdown",
                    "Newest Arrivals NOT present"
            );

            System.out.println("TEST PASSED");

        } catch (Exception e) {

            e.printStackTrace();

            AssertUtil.assertTrue(
                    false,
                    "Execution completed",
                    "TEST FAILED due to exception"
            );
        }
    }
}