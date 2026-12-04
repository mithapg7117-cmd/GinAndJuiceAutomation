package catalogtests;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.CatalogCheckPage;

public class CatalogCheckTest {
	private WebDriver driver;
	private CatalogCheckPage page;

	@BeforeClass
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.get("https://ginandjuice.shop/catalog");
		page = new CatalogCheckPage(driver);
	}

	@Test(priority = 1)
	public void verifyProductPrices() {
		List<WebElement> priceList = page.getPrices();
		Assert.assertTrue(priceList.size() > 0, "Prices not found");

		for (WebElement p : priceList) {
			String priceText = p.getText().trim();
			Assert.assertTrue(priceText.startsWith("$") && priceText.matches("\\$\\d+\\.\\d{2}"),
					"Invalid price format: " + priceText);
		}
	}

	@Test(priority = 2)
	public void verifyStarRatings() {
		List<WebElement> ratingList = page.getRatings();
		Assert.assertTrue(ratingList.size() > 0, "Star ratings not found");
		for (WebElement r : ratingList) {
			Assert.assertTrue(r.isDisplayed(), "Rating not displayed");
		}
	}

	@Test(priority = 3)
	public void verifyProductImagesLoaded() {
		List<WebElement> imgList = page.getImages();
		Assert.assertTrue(imgList.size() > 0, "Images not found");
		for (WebElement img : imgList) {
			Assert.assertTrue(img.isDisplayed() && page.isImageLoaded(img),
					"Broken image found: " + img.getAttribute("src"));
		}
	}

	@Test(priority = 4)
	public void verifyScrollAndCardAlignment() throws InterruptedException
	{
		page.scrollTopToBottom();
		List<WebElement> cardList = page.getCards();
		Assert.assertTrue(cardList.size() > 0, "Cards not found");

		for (int i = 0; i < cardList.size(); i++) {
			WebElement current = cardList.get(i);
			Assert.assertTrue(current.isDisplayed(), "Card not displayed");
			Rectangle r1 = current.getRect();

			for (int j = i + 1; j < cardList.size(); j++) {
				Rectangle r2 = cardList.get(j).getRect();
				boolean overlapX = r1.getX() < r2.getX() + r2.getWidth() && r1.getX() + r1.getWidth() > r2.getX();
				boolean overlapY = r1.getY() < r2.getY() + r2.getHeight() && r1.getY() + r1.getHeight() > r2.getY();
				Assert.assertFalse(overlapX && overlapY, "Cards are overlapping");
			}
		}
	}

	@AfterClass
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
}