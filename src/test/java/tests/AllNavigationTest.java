package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.NavigationPage;

public class AllNavigationTest extends BaseTest {
    private NavigationPage navPage;

    @BeforeClass
    public void setUpClass() {
        driver.get(BASE_URL);
        navPage = new NavigationPage(driver);
    }

    @BeforeMethod
    public void goToHomePage() {
        if (!navPage.getCurrentUrl().equals(BASE_URL)) {
            navPage.openUrl(BASE_URL);
        }
    }

    @Test(priority = 1)
    public void verifyHomePageTitle() {
        String actualTitle = navPage.getPageTitle();
        System.out.println("Page Title: " + actualTitle);
        Assert.assertFalse(actualTitle.isEmpty(), "Page title should not be empty");
    }

    @Test(priority = 2)
    public void verifyHeaderLinksNavigation() {
        navPage.clickProducts();
        Assert.assertTrue(navPage.getCurrentUrl().toLowerCase().contains("catalog"),
                "Should navigate to product page");
    }

    @Test(priority = 3)
    public void verifyBlogLinkNavigation() {
        navPage.clickBlog();
        Assert.assertTrue(navPage.getCurrentUrl().toLowerCase().contains("blog"),
                "Should navigate to blog page");
    }

    @Test(priority = 4)
    public void verifyOurStoryLinkNavigation() {
        navPage.clickOurStory();
        Assert.assertTrue(navPage.getCurrentUrl().toLowerCase().contains("about"),
                "Should open company story page");
    }

    @Test(priority = 5)
    public void verifyUserAccountIcon() {
        navPage.clickAccountIcon();
        Assert.assertTrue(navPage.getCurrentUrl().toLowerCase().contains("login"),
                "Login or account page should open");
    }

    @Test(priority = 6)
    public void verifyCartIcon() {
        navPage.clickCartIcon();
        Assert.assertTrue(navPage.getCurrentUrl().toLowerCase().contains("cart"),
                "Shopping cart page should open");
    }

    @Test(priority = 7)
    public void verifyNavBarVisibleOnPages() {
        navPage.clickProducts();
        Assert.assertTrue(navPage.isNavBarDisplayed(), "Navigation bar should be visible on Products page");

        navPage.openUrl(BASE_URL);
        Assert.assertTrue(navPage.isNavBarDisplayed(), "Navigation bar should be visible on Home page");
    }

    @Test(priority = 8)
    public void verifyLogoRedirectsToHome() {
        navPage.clickBlog();
        Assert.assertTrue(navPage.isLogoDisplayed(), "Logo should be visible");

        navPage.clickLogo();
        Assert.assertEquals(navPage.getCurrentUrl(), BASE_URL, "Should return user back to the home page");
    }
}