package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(id = "twotabsearchtextbox")
    WebElement searchBox;

    @FindBy(id = "s-result-sort-select")
    WebElement sortDropdown;

    @FindBy(xpath = "//span[contains(text(),'results')]")
    WebElement resultsText;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void searchProduct(String text) {
        wait.until(ExpectedConditions.visibilityOf(searchBox));
        searchBox.clear();
        searchBox.sendKeys(text);
        searchBox.submit();
    }

    public String getResultText() {
        try {
            wait.until(ExpectedConditions.visibilityOf(resultsText));
            return resultsText.getText();
        } catch (Exception e) {
            return "Results not visible";
        }
    }

    public void selectNewest() {
        wait.until(ExpectedConditions.elementToBeClickable(sortDropdown));

        new Select(sortDropdown).selectByVisibleText("Newest Arrivals");

        // wait for page refresh (important)
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.presenceOfElementLocated(
                        By.id("s-result-sort-select")
                )));
    }

    public String getSelectedOption() {
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.id("s-result-sort-select")));

        return new Select(driver.findElement(By.id("s-result-sort-select")))
                .getFirstSelectedOption()
                .getText();
    }

    public boolean isNewestArrivalsPresent() {

        try {
            wait.until(ExpectedConditions.refreshed(
                    ExpectedConditions.presenceOfElementLocated(
                            By.id("s-result-sort-select")
                    )));

            WebElement dropdown = driver.findElement(By.id("s-result-sort-select"));
            Select select = new Select(dropdown);

            for (WebElement option : select.getOptions()) {
                if (option.getText().trim().equals("Newest Arrivals")) {
                    return true;
                }
            }
        } catch (StaleElementReferenceException e) {

            // Retry once
            WebElement dropdown = driver.findElement(By.id("s-result-sort-select"));
            Select select = new Select(dropdown);

            for (WebElement option : select.getOptions()) {
                if (option.getText().trim().equals("Newest Arrivals")) {
                    return true;
                }
            }
        }
        return false;
    }
}