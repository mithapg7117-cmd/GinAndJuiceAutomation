package catalogtests;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.ProductDetailsPage;

public class ProductDetailsTest 
{
    private WebDriver driver;
    private ProductDetailsPage detailsPage;

    @BeforeClass
    public void setUp() 
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        detailsPage = new ProductDetailsPage(driver);
    }

    @Test(priority = 1)
    public void openProductDetails() 
    {
        detailsPage.openCatalog();
        detailsPage.clickViewDetails();
        Assert.assertTrue(detailsPage.getCurrentUrl().contains("productId"));
    }

    @Test(priority = 2)
    public void titleAndPrice() 
    {
        Assert.assertFalse(detailsPage.getTitleText().isEmpty());
        Assert.assertTrue(detailsPage.getPriceText().startsWith("$"));
    }

    @Test(priority = 3)
    public void imageAndRating() 
    {
        Assert.assertTrue(detailsPage.isImageLoaded());
        Assert.assertTrue(detailsPage.isRatingDisplayed());
    }

    @Test(priority = 4)
    public void description() 
    {
        Assert.assertTrue(detailsPage.isDescriptionDisplayed());
    }

    @Test(priority = 5)
    public void breadcrumbPath() 
    {
        Assert.assertTrue(detailsPage.isBreadcrumbDisplayed());
    }

    @Test(priority = 6)
    public void selectLocationAndCheckStock() 
    {
        detailsPage.selectStoreByIndex(0);
        detailsPage.clickCheckStock();
        Assert.assertFalse(detailsPage.getStockResultText().isEmpty());
    }

    @Test(priority = 7)
    public void selectQuantityAndAddToCart() 
    {
        detailsPage.selectQuantity("2");
        detailsPage.clickAddToCart();
        Assert.assertTrue(detailsPage.getCurrentUrl().contains("productId"));
    }

    @Test(priority = 8)
    public void scrollAndViewCart() throws InterruptedException 
    {
        detailsPage.scrollDownAndUp();
        detailsPage.clickViewCart();
        Assert.assertTrue(detailsPage.getCurrentUrl().contains("/cart"));
    }

    @Test(priority = 9)
    public void breadcrumbProductsNavigation() 
    {
        detailsPage.openCatalog();
        detailsPage.clickViewDetails();
        detailsPage.clickBreadcrumbProducts();
        Assert.assertTrue(detailsPage.getCurrentUrl().contains("/catalog"));
    }

    @AfterClass
    public void tearDown() 
    {
        if (driver != null) 
        {
            driver.quit();
        }
    }
}