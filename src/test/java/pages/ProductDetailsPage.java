package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductDetailsPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By viewDetailsLink = By.xpath("(//section[contains(@class,'list-tiles')]//a[contains(@href,'productId')])[1]");
    private By breadcrumb = By.cssSelector("ul.breadcrumbs");
    private By breadcrumbProducts = By.cssSelector("ul.breadcrumbs a[href*='catalog']");
    private By productImage = By.cssSelector("section.product img.product-image");
    private By productTitle = By.cssSelector("section.product h3");
    private By productPrice = By.cssSelector("span.price-rating span.price");
    private By productRating = By.cssSelector("span.price-rating img");
    private By productDescription = By.cssSelector("span.description");
    private By storeSelect = By.cssSelector("form#stockCheckForm select");
    private By checkStockBtn = By.cssSelector("form#stockCheckForm button[type='submit']");
    private By stockResult = By.id("stockCheckResult");
    private By quantitySelect = By.cssSelector("select.product-quantity");
    private By addToCartBtn = By.cssSelector("form#addToCartForm button[type='submit']");
    private By viewCartLink = By.cssSelector("span.view-cart-button a");

    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openCatalog() {
        driver.get("https://ginandjuice.shop/catalog");
        wait.until(ExpectedConditions.elementToBeClickable(viewDetailsLink));
    }

    public void clickViewDetails() {
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(viewDetailsLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", link);
        link.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(breadcrumb));
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getTitleText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle)).getText().trim();
    }

    public String getPriceText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productPrice)).getText().trim();
    }

    public boolean isImageLoaded() {
        WebElement img = wait.until(ExpectedConditions.visibilityOfElementLocated(productImage));
        Object loaded = ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].complete && arguments[0].naturalWidth > 0;", img);
        return img.isDisplayed() && Boolean.TRUE.equals(loaded);
    }

    public boolean isRatingDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productRating)).isDisplayed();
    }

    public boolean isDescriptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productDescription)).isDisplayed();
    }

    public boolean isBreadcrumbDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(breadcrumb)).isDisplayed();
    }

    public void clickBreadcrumbProducts() {
        wait.until(ExpectedConditions.elementToBeClickable(breadcrumbProducts)).click();
    }

    public void selectStoreByIndex(int index) {
        WebElement dd = wait.until(ExpectedConditions.visibilityOfElementLocated(storeSelect));
        new Select(dd).selectByIndex(index);
    }

    public void clickCheckStock() {
        wait.until(ExpectedConditions.elementToBeClickable(checkStockBtn)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(stockResult));
    }

    public String getStockResultText() {
        return driver.findElement(stockResult).getText().trim();
    }

    public void selectQuantity(String qty) {
        WebElement dd = wait.until(ExpectedConditions.visibilityOfElementLocated(quantitySelect));
        new Select(dd).selectByVisibleText(qty);
    }

    public void clickAddToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
    }

    public void clickViewCart() {
        wait.until(ExpectedConditions.elementToBeClickable(viewCartLink)).click();
    }

    public void scrollDownAndUp() throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(1000);
        js.executeScript("window.scrollTo(0, 0);");
    }
}