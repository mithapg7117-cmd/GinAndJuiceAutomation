package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CatalogCheckPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By cards = By.xpath("//section[contains(@class,'list-tiles')]//a[contains(@href,'productId')]");
    private By prices = By.xpath("//section[contains(@class,'list-tiles')]//span[contains(@class,'price')]");
    private By ratings = By.xpath("//section[contains(@class,'list-tiles')]//img[contains(@src,'rating')]");
    private By images = By.xpath("//section[contains(@class,'list-tiles')]//a/img[1]");

    public CatalogCheckPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public List<WebElement> getPrices() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cards));
        return driver.findElements(prices);
    }

    public List<WebElement> getRatings() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cards));
        return driver.findElements(ratings);
    }

    public List<WebElement> getImages() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cards));
        return driver.findElements(images);
    }

    public List<WebElement> getCards() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cards));
        return driver.findElements(cards);
    }

    public boolean isImageLoaded(WebElement img) {
        Object loaded = ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].complete && arguments[0].naturalWidth > 0;", img);
        return Boolean.TRUE.equals(loaded);
    }

    public void scrollTopToBottom() throws InterruptedException
    {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(1500);
        js.executeScript("window.scrollTo(0, 0);");
        Thread.sleep(1500);
    }
}