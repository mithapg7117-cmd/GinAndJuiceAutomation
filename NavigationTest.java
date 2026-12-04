package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class NavigationTest 
{
	WebDriver driver;
	String baseUrl="https://ginandjuice.shop/";
	
	@BeforeClass
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(baseUrl);
	}
	
	@BeforeMethod
    public void goToHomePage() 
	{
       
        if (!driver.getCurrentUrl().equals(baseUrl))
        {
            driver.get(baseUrl);
        }
    }
	
	@Test(priority = 1)
    public void verifyHomePageTitle()
	{
        String actualTitle = driver.getTitle();
        System.out.println("Page Title: " + actualTitle);
        Assert.assertFalse(actualTitle.isEmpty(), "Page title should not be empty");
    }

    @Test(priority = 2)
    public void verifyHeaderLinksNavigation()
    {
        driver.findElement(By.linkText("PRODUCTS")).click();
        Assert.assertTrue(driver.getCurrentUrl().toLowerCase().contains("catalog"),
                "Should navigate to product page");
    }
    
    @Test(priority = 3)
    public void verifyBlogLinkNavigation() {
        driver.findElement(By.linkText("BLOG")).click();
        Assert.assertTrue(driver.getCurrentUrl().toLowerCase().contains("blog"),
                "Should navigate to blog page");
    }

    @Test(priority = 4)
    public void verifyOurStoryLinkNavigation() 
    {
        driver.findElement(By.partialLinkText("STORY")).click();
        Assert.assertTrue(driver.getCurrentUrl().toLowerCase().contains("about"),
                "Should open company story page");
    }

    @Test(priority = 5)
    public void verifyUserAccountIcon() 
    {
       
        WebElement accountIcon = driver.findElement(By.cssSelector("a[href*='login'], a[href*='account']"));
        accountIcon.click();
        Assert.assertTrue(driver.getCurrentUrl().toLowerCase().contains("login")
                || driver.getCurrentUrl().toLowerCase().contains("account"),
                "Login or account page should open");
    }
    
    @Test(priority = 6)
    public void verifyCartIcon() {
        WebElement cartIcon = driver.findElement(By.cssSelector("a[href*='cart']"));
        cartIcon.click();
        Assert.assertTrue(driver.getCurrentUrl().toLowerCase().contains("cart"),
                "Shopping cart page should open");
    }
   
    @Test(priority = 7)
    public void verifyNavBarVisibleOnPages() 
    {
        driver.findElement(By.linkText("PRODUCTS")).click();
        WebElement navBar = driver.findElement(By.tagName("nav"));
        Assert.assertTrue(navBar.isDisplayed(), "Navigation bar should be visible on Products page");
        driver.get(baseUrl);
        navBar = driver.findElement(By.tagName("nav"));
        Assert.assertTrue(navBar.isDisplayed(), "Navigation bar should be visible on Home page");
    }
    
    @Test(priority = 8)
    public void verifyLogoRedirectsToHome() 
    {
        
        driver.findElement(By.linkText("BLOG")).click();
       
        
        WebElement logo = driver.findElement(By.cssSelector("a[href='/'], img[alt*='Gin']"));
        Assert.assertTrue(logo.isDisplayed(), "Logo should be visible");
        logo.click();

        Assert.assertEquals(driver.getCurrentUrl(), baseUrl, "Should user back to the home page");
    }
    
    @AfterMethod
    public void afterEachTest()
    {
        System.out.println("Finished test. Current URL: " + driver.getCurrentUrl());
    }

    @AfterClass
    public void closeBrowser() 
    {
        if (driver != null) 
        {
            driver.quit();
        }
    }
}

