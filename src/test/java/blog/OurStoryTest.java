package blog;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pages.OurStoryPage;

public class OurStoryTest {
    private WebDriver driver;
    private OurStoryPage ourStoryPage;

    @BeforeClass
    public void setUp() 
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        ourStoryPage = new OurStoryPage(driver);
    }

    @Test(priority = 1)
    public void openOurStoryPage() {
        ourStoryPage.openHomePage();
        ourStoryPage.clickOurStoryFromMenu();
        Assert.assertTrue(ourStoryPage.getCurrentUrl().contains("/about"));
        Assert.assertTrue(ourStoryPage.isOurStoryLoaded());
    }

    @Test(priority = 2)
    public void storyTextAndHeadings() {
        ourStoryPage.openOurStoryDirectly();
        Assert.assertTrue(ourStoryPage.areStoryHeadingsAndTextPresent());
    }

    @Test(priority = 3)
    public void videoOrImageDisplayed() {
        ourStoryPage.openOurStoryDirectly();
        Assert.assertTrue(ourStoryPage.isVideoOrPosterPresent());
    }

    @Test(priority = 4)
    public void storyLinksWork() {
        ourStoryPage.openOurStoryDirectly();
        String originalWindow = driver.getWindowHandle();
        String beforeUrl = ourStoryPage.getCurrentUrl();
        ourStoryPage.clickFirstStoryLink();

        if (driver.getWindowHandles().size() > 1) {
            for (String handle : driver.getWindowHandles()) {
                if (!handle.equals(originalWindow)) {
                    driver.switchTo().window(handle);
                    Assert.assertFalse(driver.getCurrentUrl().isEmpty());
                    driver.close();
                    driver.switchTo().window(originalWindow);
                }
            }
        } else {
            Assert.assertNotEquals(ourStoryPage.getCurrentUrl(), beforeUrl);
        }
    }

    @Test(priority = 5)
    public void productsLinkFromOurStory() {
        ourStoryPage.openOurStoryDirectly();
        ourStoryPage.clickTopNavLinkByHref("catalog");
        Assert.assertFalse(ourStoryPage.getCurrentUrl().endsWith("/about"));
    }

    @Test(priority = 6)
    public void blogLinkFromOurStory() {
        ourStoryPage.openOurStoryDirectly();
        ourStoryPage.clickTopNavLinkByHref("/blog");
        Assert.assertTrue(ourStoryPage.getCurrentUrl().contains("/blog"));
    }

    @Test(priority = 7)
    public void loginPageLinkFromOurStory() {
        ourStoryPage.openOurStoryDirectly();
        ourStoryPage.clickAccountOrLoginIcon();
        Assert.assertTrue(ourStoryPage.getCurrentUrl().contains("/login")
                || ourStoryPage.getCurrentUrl().contains("/my-account"));
    }

    @Test(priority = 8)
    public void myAccountLinkFromOurStory() {
        driver.get("https://ginandjuice.shop/login");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[name='username']"))).sendKeys("carlos");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[type='password']"))).sendKeys("hunter2");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        ourStoryPage.openOurStoryDirectly();
        ourStoryPage.clickAccountOrLoginIcon();
        Assert.assertTrue(ourStoryPage.getCurrentUrl().contains("account")
                || ourStoryPage.getCurrentUrl().contains("/login"));
    }

    @Test(priority = 9)
    public void cartPageLinkFromOurStory() {
        ourStoryPage.openOurStoryDirectly();
        ourStoryPage.clickCartIcon();
        Assert.assertTrue(ourStoryPage.getCurrentUrl().contains("/cart"));
    }

    @Test(priority = 10)
    public void smallScreenSize() {
        ourStoryPage.openOurStoryDirectly();
        ourStoryPage.setSmallWindowSize();
        Assert.assertTrue(ourStoryPage.isOurStoryLoaded());
        ourStoryPage.maximizeWindow();
    }

    @Test(priority = 11)
    public void refreshPage() {
        ourStoryPage.openOurStoryDirectly();
        ourStoryPage.refreshPage();
        Assert.assertTrue(ourStoryPage.isOurStoryLoaded());
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
