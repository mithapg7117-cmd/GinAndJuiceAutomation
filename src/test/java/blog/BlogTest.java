package blog;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pages.BlogPage;
public class BlogTest 
{
    private WebDriver driver;
    private BlogPage blogPage;

    @BeforeClass
    public void setUp() 
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        blogPage = new BlogPage(driver);
    }

    @Test(priority = 1)
    public void pageLoad() 
    {
        blogPage.openBlogPage();
        Assert.assertTrue(blogPage.getCurrentUrl().contains("/blog"));
        Assert.assertTrue(blogPage.isSearchBarDisplayed());
        Assert.assertTrue(blogPage.getBlogPostCount() >= 1);
    }

    @Test(priority = 2)
    public void headerLinks() 
    {
        blogPage.openBlogPage();
        blogPage.clickHeaderLink("PRODUCTS");
        Assert.assertFalse(blogPage.getCurrentUrl().endsWith("/blog"));

        blogPage.openBlogPage();
        blogPage.clickHeaderLink("OUR STORY");
        Assert.assertFalse(blogPage.getCurrentUrl().endsWith("/blog"));
    }

    @Test(priority = 3)
    public void postCards() 
    {
        blogPage.openBlogPage();
        Assert.assertTrue(blogPage.arePostCardsComplete());
    }

    @Test(priority = 4)
    public void tc_blog_04_viewPost() 
    {
        blogPage.openBlogPage();
        blogPage.openFirstBlogPost();
        Assert.assertTrue(blogPage.getCurrentUrl().contains("/blog/post") || blogPage.getPageText().length() > 0);
    }

    @Test(priority = 5)
    public void searchValid() 
    {
        blogPage.openBlogPage();
        blogPage.searchWithEnter("Hairy Day");
        Assert.assertTrue(blogPage.getPageText().toUpperCase().contains("A HAIRY DAY"));
    }

    @Test(priority = 6)
    public void searchPartial() 
    {
        blogPage.openBlogPage();
        blogPage.searchWithClick("Ginny");
        Assert.assertTrue(blogPage.getPageText().toLowerCase().contains("ginny"));
    }

    @Test(priority = 7)
    public void searchCapitalLetters() 
    {
        blogPage.openBlogPage();
        blogPage.searchWithClick("TRAINING DAY");
        Assert.assertTrue(blogPage.getPageText().toUpperCase().contains("TRAINING DAY"));
    }

    @Test(priority = 8)
    public void searchSmallLetters() {
        blogPage.openBlogPage();
        blogPage.searchWithClick("training day");
        Assert.assertTrue(blogPage.getPageText().toUpperCase().contains("TRAINING DAY"));
    }

    @Test(priority = 9)
    public void searchInvalid() {
        blogPage.openBlogPage();
        blogPage.searchWithClick("RandomBlog999");
        Assert.assertEquals(blogPage.getBlogPostCount(), 0);
    }

    @Test(priority = 10)
    public void searchEmpty() {
        blogPage.openBlogPage();
        blogPage.searchWithClick("");
        Assert.assertTrue(blogPage.getBlogPostCount() >= 1);
        Assert.assertTrue(blogPage.isPopupMessageDisplayed(),
                "BUG_3:Expected popup message when clicking search with empty box.");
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
