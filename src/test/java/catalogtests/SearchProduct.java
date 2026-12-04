package catalogtests;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.SearchPage;

public class SearchProduct {
	private WebDriver driver;
	private SearchPage searchPage;
	private static final String CATALOG_URL = "https://ginandjuice.shop/catalog";

	@BeforeClass
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(CATALOG_URL);
		searchPage = new SearchPage(driver, Duration.ofSeconds(100));
	}

	@BeforeMethod
	public void goToProductPage() {
		if (!searchPage.getCurrentUrl().equals(CATALOG_URL)) {
			searchPage.openUrl(CATALOG_URL);
		}
	}

	@Test(priority = 1)
	public void verifySearchFullProductName() {
		searchPage.searchProduct("PINEAPPLE EDITION COCKTAIL");

		Assert.assertFalse(searchPage.hasNoResultsMessage(),
				"Bug: Uppercase full product name search showed 'Sorry! No result found'");

		Assert.assertTrue(searchPage.pageSourceContainsIgnoreCase("pineapple edition cocktail"),
				"Expected product not shown in search results");
	}

	@Test(priority = 2)
	public void verifySearchPartialWord() {
		searchPage.searchProduct("overlays");
		List<String> titles = searchPage.getProductTitleTexts();

		Assert.assertTrue(titles.size() > 0, "No products found for partial word overlays");
		for (String title : titles) {
			Assert.assertTrue(title.toLowerCase().contains("overlays"),
					"Unexpected product shown for overlays search: " + title);
		}
	}

	@Test(priority = 3)
	public void verifySearchLowercaseLetters() {
		searchPage.searchProduct("pineapple");
		Assert.assertTrue(searchPage.pageSourceContainsIgnoreCase("pineapple edition cocktail"),
				"PINEAPPLE EDITION COCKTAIL did not appear for lowercase search");
	}

	@Test(priority = 4)
	public void verifySearchNonExistentProduct() {
		searchPage.searchProduct("InvalidProduct999");
		Assert.assertTrue(searchPage.isHeadingDisplayed(), "Page did not remain stable after invalid product search");
		Assert.assertEquals(searchPage.getProductCardCount(), 0,
				"Expected no products for non-existent product search");
	}

	@Test(priority = 5)
	public void verifySearchSpecialCharacters() {
		searchPage.searchProduct("@#$%&*");
		Assert.assertTrue(searchPage.isHeadingDisplayed(), "Page broke or showed error on special character search");
		Assert.assertFalse(searchPage.pageSourceContainsIgnoreCase("error page"),
				"Error page displayed for special characters");
	}

	@Test(priority = 6)
	public void verifyProductPricesShownProperly() {
		List<String> prices = searchPage.getProductPriceTexts();
		Assert.assertTrue(prices.size() > 0, "No product prices found on catalog page");

		for (String priceText : prices) {
			Assert.assertTrue(priceText.matches("^\\$\\d+\\.\\d{2}$"), "Price format invalid: " + priceText);
		}
	}

	@Test(priority = 7)
	public void verifyEmptySearch() {
		searchPage.searchProduct("");
		Assert.assertTrue(searchPage.isAlertPresentOnEmptySearch(), "Bug: No popup/alert displayed on empty search");
	}

	@AfterMethod
	public void afterEachTest() {
		System.out.println("Finished test. Current URL: " + searchPage.getCurrentUrl());
	}

	@AfterClass
	public void closeBrowser() {
		if (driver != null) {
			driver.quit();
		}
	}
}