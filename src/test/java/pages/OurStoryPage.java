package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OurStoryPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By ourStoryLink = By.cssSelector("a[href='/about']");
    private By ourStorySection = By.cssSelector("section#ourStory");
    private By mainHeading = By.cssSelector("div#aboutTitle h1");
    private By aboutContent = By.cssSelector("section#aboutContent");
    private By storyHeadings = By.cssSelector("section#aboutContent h3");
    private By videoElement = By.cssSelector("div.about-video video");
    private By storyLinks = By.cssSelector("section#aboutContent a[href]");

    public OurStoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openHomePage() {
        driver.get("https://ginandjuice.shop/");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
    }

    public void openOurStoryDirectly() {
        driver.get("https://ginandjuice.shop/about");
        wait.until(ExpectedConditions.presenceOfElementLocated(ourStorySection));
    }

    public void clickOurStoryFromMenu() {
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(ourStoryLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true); arguments[0].click();", link);
        wait.until(ExpectedConditions.urlContains("/about"));
        wait.until(ExpectedConditions.presenceOfElementLocated(ourStorySection));
    }

    public void clickTopNavLinkByHref(String hrefPart) {
        By locator = By.cssSelector("nav a[href*='" + hrefPart + "'], header a[href*='" + hrefPart + "']");
        WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true); arguments[0].click();", el);
    }

    public void clickAccountOrLoginIcon() {
        By accountIcon = By.cssSelector("a.account-icon, a[href='/login'], a[href='/my-account']");
        WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(accountIcon));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true); arguments[0].click();", el);
    }

    public void clickCartIcon() {
        By cartIcon = By.cssSelector("a[href*='/cart'], span.cart-icon a, div.cart-icon a");
        WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(cartIcon));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true); arguments[0].click();", el);
    }

    public boolean isOurStoryLoaded() {
        String headingText = wait.until(ExpectedConditions.presenceOfElementLocated(mainHeading)).getText().trim();
        return headingText.toUpperCase().contains("OUR STORY")
                && !driver.findElements(aboutContent).isEmpty();
    }

    public boolean areStoryHeadingsAndTextPresent() {
        boolean hasHeadings = !driver.findElements(storyHeadings).isEmpty();
        String bodyText = driver.findElement(By.tagName("body")).getText().trim();
        return hasHeadings && bodyText.length() > 100;
    }

    public boolean isVideoOrPosterPresent() {
        List<WebElement> videos = driver.findElements(videoElement);
        if (videos.isEmpty()) {
            return false;
        }
        String poster = videos.get(0).getAttribute("poster");
        return poster != null && !poster.trim().isEmpty();
    }

    public void clickFirstStoryLink() {
        List<WebElement> links = driver.findElements(storyLinks);
        if (!links.isEmpty()) {
            WebElement target = links.get(0);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true); arguments[0].click();", target);
        }
    }

    public void setSmallWindowSize() {
        driver.manage().window().setSize(new Dimension(375, 812));
    }

    public void maximizeWindow() {
        driver.manage().window().maximize();
    }

    public boolean hasNoHorizontalOverflow() {
        Object result = ((JavascriptExecutor) driver).executeScript(
                "return document.documentElement.scrollWidth <= window.innerWidth;");
        return Boolean.TRUE.equals(result);
    }

    public void refreshPage() {
        driver.navigate().refresh();
        wait.until(ExpectedConditions.presenceOfElementLocated(ourStorySection));
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
