package tests;

import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.FooterPage;

public class FooterNavigationTest extends BaseTest 
{
    private FooterPage footerPage;

    @BeforeClass
    public void setUpClass() {
        driver.get(BASE_URL);
        footerPage = new FooterPage(driver, Duration.ofSeconds(100));
    }

    @BeforeMethod
    public void ensureOnBasePage() {
        if (!footerPage.getCurrentUrl().equals(BASE_URL)) {
            footerPage.openUrl(BASE_URL);
        }
    }

    @Test(priority = 1)
    public void verifyFooterBranding() {
        Assert.assertTrue(footerPage.isBrandingVisible(),
                "PortSwigger logo and copyright text should be visible in footer");
    }

    @Test(priority = 2)
    public void verifyFooterProductsLink() {
        footerPage.clickProductsLink();
        Assert.assertTrue(footerPage.waitForUrlContains("catalog"),
                "Should navigate to catalog page from footer Products link");
    }

    @Test(priority = 3)
    public void verifyFooterOurStoryLink() {
        footerPage.clickOurStoryLink();
        Assert.assertTrue(footerPage.waitForUrlContains("about"),
                "Should navigate to Our Story page from footer");
    }

    @Test(priority = 4)
    public void verifyFooterBlogLink() {
        footerPage.clickBlogLink();
        Assert.assertTrue(footerPage.waitForUrlContains("blog"),
                "Should navigate to Blog page from footer");
    }

    @Test(priority = 5)
    public void verifyNewsletterEmailBoxReady() {
        Assert.assertTrue(footerPage.isEmailBoxReady(),
                "Newsletter email input should be displayed and enabled");
        footerPage.typeInEmailBox("test@example.com");
        Assert.assertEquals(footerPage.getEmailBoxValue(), "test@example.com");
    }

    @Test(priority = 7)
    public void verifyNewsletterSubscriptionFlow() {
        footerPage.clearAndEnterEmail("sampleuser@example.com");
        footerPage.clickSubscribe();
        Assert.assertTrue(footerPage.isThankYouMessageVisible(),
                "Thank you message should appear after subscribing");
    }

    @Test(priority = 6)
    public void verifyEmptyEmailValidation() {
        footerPage.clearAndEnterEmail("");
        footerPage.clickSubscribe();
        Assert.assertFalse(footerPage.getValidationMessage().isEmpty(),
                "Browser validation message should appear for empty email");
    }
}