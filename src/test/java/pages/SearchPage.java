package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By searchBox = By.id("searchBar");
    private By heading = By.tagName("h1");
    private By noResultsHeading = By.xpath("//div[contains(@class,'no-results')]//h2");
    private By productTitles = By.xpath("//section[contains(@class,'list-tiles')]//h3");
    private By productCards = By.xpath("//section[contains(@class,'list-tiles')]//a[contains(@href,'productId')]");
    private By productPrices = By.xpath("//section[contains(@class,'list-tiles')]//span[contains(@class,'price')]");

    public SearchPage(WebDriver driver, Duration timeout) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, timeout);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void openUrl(String url) {
        driver.get(url);
    }

    public void searchProduct(String keyword) {
        WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        box.clear();
        box.sendKeys(keyword);
        box.submit();
        wait.until(ExpectedConditions.visibilityOfElementLocated(heading));
    }

    public boolean hasNoResultsMessage() {
        List<WebElement> elements = driver.findElements(noResultsHeading);
        return !elements.isEmpty();
    }

    public boolean pageSourceContainsIgnoreCase(String text) {
        return driver.getPageSource().toLowerCase().contains(text.toLowerCase());
    }

    public List<String> getProductTitleTexts() {
        List<WebElement> elements = driver.findElements(productTitles);
        List<String> titles = new ArrayList<>();
        for (WebElement el : elements) {
            titles.add(el.getText().trim());
        }
        return titles;
    }

    public boolean isHeadingDisplayed() {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(heading));
        return el.isDisplayed();
    }

    public int getProductCardCount() {
        return driver.findElements(productCards).size();
    }

    public List<String> getProductPriceTexts() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productPrices));
        List<WebElement> elements = driver.findElements(productPrices);
        List<String> prices = new ArrayList<>();
        for (WebElement el : elements) {
            prices.add(el.getText().trim());
        }
        return prices;
    }

    public boolean isAlertPresentOnEmptySearch() {
        try {
            driver.switchTo().alert();
            return true;
        } catch (NoAlertPresentException e) {
            return false;
        }
    }
}