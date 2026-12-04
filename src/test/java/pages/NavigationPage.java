package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NavigationPage {
	private WebDriver driver;
	private WebDriverWait wait;

	// Locators
	private By productsLink = By.linkText("PRODUCTS");
	private By blogLink = By.linkText("BLOG");
	private By storyLink = By.partialLinkText("STORY");
	private By accountIcon = By.cssSelector("a[href*='login'], a[href*='account']");
	private By cartIcon = By.cssSelector("a[href*='cart']");
	private By navBar = By.tagName("nav");
	private By logo = By.cssSelector("a[href='/'], img[alt*='Gin']");

	public NavigationPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	public String getPageTitle() {
		return driver.getTitle();
	}

	public String getCurrentUrl() {
		return driver.getCurrentUrl();
	}

	public void openUrl(String url) {
		driver.get(url);
	}

	public void clickProducts() {
		wait.until(ExpectedConditions.elementToBeClickable(productsLink)).click();
	}

	public void clickBlog() {
		wait.until(ExpectedConditions.elementToBeClickable(blogLink)).click();
	}

	public void clickOurStory() {
		wait.until(ExpectedConditions.elementToBeClickable(storyLink)).click();
	}

	public void clickAccountIcon() {
		wait.until(ExpectedConditions.elementToBeClickable(accountIcon)).click();
	}

	public void clickCartIcon() {
		wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
	}

	public boolean isNavBarDisplayed() {
		WebElement nav = wait.until(ExpectedConditions.visibilityOfElementLocated(navBar));
		return nav.isDisplayed();
	}

	public boolean isLogoDisplayed() {
		WebElement logoEl = wait.until(ExpectedConditions.visibilityOfElementLocated(logo));
		return logoEl.isDisplayed();
	}

	public void clickLogo() {
		wait.until(ExpectedConditions.elementToBeClickable(logo)).click();
	}
}
