package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FooterPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By emailInput = By.cssSelector("input[name='email'], input[type='email'], input[placeholder*='Email']");
    private By subscribeSubmitBtn = By.xpath("//div[@id='subscribe']//button[@type='submit']");
    private By productsFooterLink = By.xpath("//section[contains(@class,'footer-lower')]//a[normalize-space()='Products']");
    private By ourStoryFooterLink = By.xpath("//section[contains(@class,'footer-lower')]//a[normalize-space()='Our story']");
    private By blogFooterLink = By.xpath("//section[contains(@class,'footer-lower')]//a[normalize-space()='Blog']");
    private By couponPopupText = By.xpath("//dialog[@id='coupon-dialog']//*[contains(translate(text(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'20% OFF EVERYTHING')]");
    private By couponCloseBtn = By.cssSelector("dialog#coupon-dialog button.close-button");
    private By thankYouText = By.xpath("//div[contains(@class,'newsletter-signup-response')]//*[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'thank you for subscribing')]");
    private By portSwiggerLogo = By.cssSelector("div.portswigger-logo");
    private By copyrightText = By.xpath("//*[contains(text(),'2023 PortSwigger Ltd.')]");

    public FooterPage(WebDriver driver, Duration timeout) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, timeout);
    }

    private void scrollTo(WebElement el) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", el);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void openUrl(String url) {
        driver.get(url);
    }

    public boolean waitForUrlContains(String part) {
        return wait.until(ExpectedConditions.urlContains(part));
    }

    public void clickProductsLink() {
        WebElement link = driver.findElement(productsFooterLink);
        scrollTo(link);
        link.click();
    }

    public void clickOurStoryLink() {
        WebElement link = driver.findElement(ourStoryFooterLink);
        scrollTo(link);
        link.click();
    }

    public void clickBlogLink() {
        WebElement link = driver.findElement(blogFooterLink);
        scrollTo(link);
        link.click();
    }

    public boolean isEmailBoxReady() {
        WebElement box = wait.until(ExpectedConditions.presenceOfElementLocated(emailInput));
        scrollTo(box);
        return box.isDisplayed() && box.isEnabled();
    }

    public void typeInEmailBox(String email) {
        WebElement box = wait.until(ExpectedConditions.presenceOfElementLocated(emailInput));
        scrollTo(box);
        box.sendKeys(email);
    }

    public String getEmailBoxValue() {
        WebElement box = wait.until(ExpectedConditions.presenceOfElementLocated(emailInput));
        return box.getAttribute("value");
    }

    public void clearAndEnterEmail(String email) {
        WebElement box = wait.until(ExpectedConditions.presenceOfElementLocated(emailInput));
        scrollTo(box);
        box.click();
        box.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        box.clear();
        if (email != null && !email.isEmpty()) {
            box.sendKeys(email);
        }
    }

    public void clickSubscribe() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(subscribeSubmitBtn));
        scrollTo(btn);
        btn.click();
    }

    public boolean isCouponPopupVisible() {
        WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(couponPopupText));
        return popup.isDisplayed();
    }

    public void closeCouponPopup() {
        WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(couponCloseBtn));
        closeBtn.click();
    }

    public boolean isThankYouMessageVisible() {
        WebElement msg = wait.until(ExpectedConditions.visibilityOfElementLocated(thankYouText));
        return msg.isDisplayed();
    }

    public String getValidationMessage() {
        WebElement box = wait.until(ExpectedConditions.presenceOfElementLocated(emailInput));
        scrollTo(box);
        return box.getAttribute("validationMessage");
    }

    public boolean isBrandingVisible() {
        WebElement logo = wait.until(ExpectedConditions.visibilityOfElementLocated(portSwiggerLogo));
        scrollTo(logo);
        WebElement copyright = driver.findElement(copyrightText);
        return logo.isDisplayed() && copyright.isDisplayed();
    }
}
