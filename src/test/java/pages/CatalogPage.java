package pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CatalogPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By heading = By.tagName("h1");
    private By searchBox = By.id("searchBar");
    private By productCards = By.xpath("//section[contains(@class,'list-tiles')]//a[contains(@href,'productId')]");
    private By productTitles = By.xpath("//section[contains(@class,'list-tiles')]//h3");

    public CatalogPage(WebDriver driver, Duration timeout) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, timeout);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void openUrl(String url) {
        driver.get(url);
    }

    public boolean isHeadingDisplayed() {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(heading));
        return el.isDisplayed();
    }

    public boolean isSearchBoxDisplayed() {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        return el.isDisplayed();
    }

    public void scrollToBottom() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    public void scrollToTop() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
    }

    public int getProductCardCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productCards));
        List<WebElement> cards = driver.findElements(productCards);
        return cards.size();
    }

    public boolean areAllProductNamesNonEmpty() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productTitles));
        List<WebElement> titles = driver.findElements(productTitles);
        if (titles.isEmpty()) {
            return false;
        }
        for (WebElement title : titles) {
            if (title.getText().trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public void clickCategoryFilter(String categoryName) {
        By filterLocator = By.xpath("//section[contains(@class,'search-filters')]//a[normalize-space()='" + categoryName + "']");
        WebElement filterBtn = wait.until(ExpectedConditions.elementToBeClickable(filterLocator));
        filterBtn.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(productCards));
    }
}
