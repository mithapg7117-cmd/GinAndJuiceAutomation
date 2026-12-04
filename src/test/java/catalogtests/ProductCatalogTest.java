package catalogtests;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CatalogPage;

public class ProductCatalogTest {
    private WebDriver driver;
    private CatalogPage catalogPage;
    private static final String CATALOG_URL = "https://ginandjuice.shop/catalog";

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(CATALOG_URL);
        catalogPage = new CatalogPage(driver, Duration.ofSeconds(100));
    }

    @BeforeMethod
    public void goToProductPage() {
        if (!catalogPage.getCurrentUrl().equals(CATALOG_URL)) {
            catalogPage.openUrl(CATALOG_URL);
        }
    }

    @Test(priority = 1)
    public void verify_catalog_page_opens() throws InterruptedException {
        Assert.assertTrue(catalogPage.isHeadingDisplayed(), "Products heading is not visible");
        Assert.assertTrue(catalogPage.isSearchBoxDisplayed(), "Search box is not visible");

        catalogPage.scrollToBottom();
        Thread.sleep(1000);

        Assert.assertTrue(catalogPage.getProductCardCount() > 0, "Products are not loaded on catalog page");
        catalogPage.scrollToTop();
    }

    @Test(priority = 2)
    public void verifyAllProductNamesShown() {
        Assert.assertTrue(catalogPage.areAllProductNamesNonEmpty(), "No product names found or empty product name found");
    }

    @Test(priority = 3)
    public void verifyAllCategoryFilter() {
        catalogPage.clickCategoryFilter("All");
        Assert.assertTrue(catalogPage.getProductCardCount() > 0, "All filter should display catalog products");
    }

    @Test(priority = 4)
    public void verifyAccessoriesCategoryFilter() {
        catalogPage.clickCategoryFilter("Accessories");
        Assert.assertTrue(catalogPage.getCurrentUrl().contains("category=Accessories"), "URL did not update for Accessories");
        Assert.assertTrue(catalogPage.getProductCardCount() > 0, "Accessories filter should display matching products");
    }

    @Test(priority = 5)
    public void verifyAccompanimentsCategoryFilter() {
        catalogPage.clickCategoryFilter("Accompaniments");
        Assert.assertTrue(catalogPage.getCurrentUrl().contains("category=Accompaniments"), "URL did not update for Accompaniments");
        Assert.assertTrue(catalogPage.getProductCardCount() > 0, "Accompaniments filter should display matching products");
    }

    @Test(priority = 6)
    public void verifyBooksCategoryFilter() {
        catalogPage.clickCategoryFilter("Books");
        Assert.assertTrue(catalogPage.getCurrentUrl().contains("category=Books"), "URL did not update for Books");
        Assert.assertTrue(catalogPage.getProductCardCount() > 0, "Books filter should display matching products");
    }

    @Test(priority = 7)
    public void verifyGinCategoryFilter() {
        catalogPage.clickCategoryFilter("Gin");
        Assert.assertTrue(catalogPage.getCurrentUrl().contains("category=Gin"), "URL did not update for Gin");
        Assert.assertTrue(catalogPage.getProductCardCount() > 0, "Gin filter should display matching products");
    }

    @Test(priority = 8)
    public void verifyJuiceCategoryFilter() {
        catalogPage.clickCategoryFilter("Juice");
        Assert.assertTrue(catalogPage.getCurrentUrl().contains("category=Juice"), "URL did not update for Juice");
        Assert.assertTrue(catalogPage.getProductCardCount() > 0, "Juice filter should display matching products");
    }

    @AfterMethod
    public void afterEachTest() {
        System.out.println("Finished test. Current URL: " + catalogPage.getCurrentUrl());
    }

    @AfterClass
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}