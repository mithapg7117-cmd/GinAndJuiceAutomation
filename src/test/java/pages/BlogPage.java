package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BlogPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By searchInput = By.cssSelector("section.search form[action*='/blog'] input[name='search']");
    private By searchSubmitBtn = By.cssSelector("section.search form[action*='/blog'] button[type='submit']");
    private By blogListSection = By.cssSelector("section.blog-list");
    private By blogPosts = By.cssSelector("section.blog-list div.blog-post");
    private By postTitles = By.cssSelector("section.blog-list div.blog-post h2");
    private By postImages = By.cssSelector("section.blog-list div.blog-post img");
    private By viewPostLinks = By.cssSelector("section.blog-list div.blog-post a[href*='/blog/post']");

    public BlogPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openBlogPage() {
        driver.get("https://ginandjuice.shop/blog");
        wait.until(ExpectedConditions.presenceOfElementLocated(searchInput));
        wait.until(ExpectedConditions.presenceOfElementLocated(blogListSection));
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageText() {
        return driver.findElement(By.tagName("body")).getText();
    }

    public boolean isSearchBarDisplayed() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(searchInput)) != null;
    }

    public void clickHeaderLink(String linkText) {
        By linkLocator = By.xpath(
                "//nav//a[contains(translate(normalize-space(text()),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'"
                        + linkText.toLowerCase() + "')] | //header//a[contains(translate(normalize-space(text()),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'"
                        + linkText.toLowerCase() + "')]");
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(linkLocator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true); arguments[0].click();", link);
    }

    public int getBlogPostCount() {
        return driver.findElements(blogPosts).size();
    }

    public boolean arePostCardsComplete() {
        List<WebElement> posts = driver.findElements(blogPosts);
        if (posts.isEmpty()) {
            return false;
        }
        boolean hasImages = !driver.findElements(postImages).isEmpty();
        boolean hasTitles = !driver.findElements(postTitles).isEmpty();
        boolean hasViewButtons = !driver.findElements(viewPostLinks).isEmpty();
        return hasImages && hasTitles && hasViewButtons;
    }

    public void openFirstBlogPost() {
        List<WebElement> links = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(viewPostLinks));
        if (!links.isEmpty()) {
            WebElement target = links.get(0);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true); arguments[0].click();", target);
        }
    }

    public void searchWithEnter(String query) {
        WebElement input = wait.until(ExpectedConditions.presenceOfElementLocated(searchInput));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value = arguments[1];"
                        + "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));"
                        + "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
                input, query == null ? "" : query);
        input.sendKeys(Keys.RETURN);
        wait.until(ExpectedConditions.presenceOfElementLocated(blogListSection));
    }

    public void searchWithClick(String query) {
        WebElement input = wait.until(ExpectedConditions.presenceOfElementLocated(searchInput));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value = arguments[1];"
                        + "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));"
                        + "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
                input, query == null ? "" : query);
        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(searchSubmitBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        wait.until(ExpectedConditions.presenceOfElementLocated(blogListSection));
    }

    public boolean isPopupMessageDisplayed() {
        By popupLocator = By.xpath("//*[contains(@class,'popup') or contains(@class,'modal') or contains(@class,'alert') or contains(@class,'toast') or @role='alert' or @role='dialog']");
        return driver.findElements(popupLocator).stream().anyMatch(WebElement::isDisplayed);
    }
}