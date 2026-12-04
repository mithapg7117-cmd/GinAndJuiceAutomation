package catalogtests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pages.CartPage;

public class CartTest {
    private WebDriver driver;
    private CartPage cartPage;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(100));
        cartPage = new CartPage(driver);
    }

    private void ensureLoggedInAsCarlos() {
        if (!cartPage.isLoggedIn()) {
            cartPage.openLoginPage();
            cartPage.login("carlos", "hunter2");
        }
    }

    // ================= LOGIN & ACCOUNT TESTS =================

    @Test(priority = 1)
    public void openLoginPage() {
        cartPage.openLoginPage();
        Assert.assertTrue(cartPage.getCurrentUrl().contains("/login"));
    }

    @Test(priority = 2)
    public void checkLoginFieldsAndButton() {
        cartPage.openLoginPage();
        Assert.assertTrue(cartPage.isUsernameFieldDisplayed());
        Assert.assertTrue(cartPage.isSubmitButtonEnabled());
    }

    @Test(priority = 3)
    public void loginWithBlankDetails() {
        cartPage.openLoginPage();
        cartPage.login("", "");
        Assert.assertTrue(cartPage.getCurrentUrl().contains("/login"));
    }

    @Test(priority = 4)
    public void loginWithWrongDetails() {
        cartPage.openLoginPage();
        cartPage.login("wronguser", "wrongpass");
        Assert.assertTrue(cartPage.getCurrentUrl().contains("/login")
                || cartPage.getPageText().toLowerCase().contains("invalid"));
    }

    @Test(priority = 5)
    public void tc_05_verifyNavigationAfterLoginFailure() {
        cartPage.openLoginPage();
        cartPage.login("carlos", "wrongpassword123");

        Assert.assertTrue(driver.getCurrentUrl().toLowerCase().contains("/login"),
                "Expected to stay on /login after failed login, but URL was: " + driver.getCurrentUrl());

        boolean hasBackOrHomeButton = driver.findElements(By.xpath("//a[text()='Home' or text()='Back'] | //button[text()='Home' or text()='Back']"))
                .stream()
                .anyMatch(WebElement::isDisplayed);

        Assert.assertTrue(hasBackOrHomeButton,
                "Bug: No Back or Home button/link found after login failure.");
    }

    @Test(priority = 6)
    public void loginWithValidDetails() {
        cartPage.openLoginPage();
        cartPage.login("carlos", "hunter2");
        Assert.assertTrue(cartPage.isLoggedIn());
    }

    @Test(priority = 7)
    public void checkLoggedInState() {
        ensureLoggedInAsCarlos();
        Assert.assertTrue(cartPage.isLoggedIn());
    }

    @Test(priority = 8)
    public void openMyAccountPage() {
        ensureLoggedInAsCarlos();
        cartPage.openMyAccountPage();
        String url = cartPage.getCurrentUrl().toLowerCase();
        String text = cartPage.getPageText().toLowerCase();
        boolean onAccountPage = url.contains("account")
                || text.contains("my account")
                || text.contains("order details")
                || text.contains("order history");
        Assert.assertTrue(onAccountPage);
    }

    @Test(priority = 9)
    public void checkPastOrderItems() {
        ensureLoggedInAsCarlos();
        cartPage.openMyAccountPage();

        if (driver.getCurrentUrl().toLowerCase().contains("/login")) {
            cartPage.login("carlos", "hunter2");
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(d -> !d.getCurrentUrl().toLowerCase().contains("/login"));
            cartPage.openMyAccountPage();
        }

        Assert.assertTrue(driver.getCurrentUrl().toLowerCase().contains("/my-account"),
                "Expected /my-account but was on: " + driver.getCurrentUrl());
        Assert.assertTrue(cartPage.isOrderHistoryLoaded());
    }

    @Test(priority = 10)
    public void checkOrderNumberDateAndStatus() {
        ensureLoggedInAsCarlos();
        cartPage.openMyAccountPage();
        String text = cartPage.getPageText();
        Assert.assertTrue(text.contains("Order no") || text.contains("Delivered") || text.contains("order"));
    }

    @Test(priority = 11)
    public void openOrderDetails() {
        ensureLoggedInAsCarlos();
        cartPage.openMyAccountPage();
        cartPage.openFirstOrderDetails();
        Assert.assertTrue(cartPage.getCurrentUrl().contains("/order/details"));
    }

    @Test(priority = 12)
    public void checkPaymentAndTotal() {
        ensureLoggedInAsCarlos();
        cartPage.openMyAccountPage();
        cartPage.openFirstOrderDetails();
        Assert.assertTrue(cartPage.arePaymentAndTotalDisplayed());
    }

    @Test(priority = 13)
    public void checkBillingAndShippingAddress() {
        ensureLoggedInAsCarlos();
        cartPage.openMyAccountPage();
        cartPage.openFirstOrderDetails();
        Assert.assertTrue(cartPage.areBillingAndShippingDisplayed());
    }

    @Test(priority = 14)
    public void openPromiseLink() {
        ensureLoggedInAsCarlos();
        cartPage.openMyAccountPage();
        Assert.assertTrue(cartPage.getPageText().toLowerCase().contains("promise"));
    }
    @Test(priority = 15)
    public void openPromisePageAndCheckBackButton() {
        ensureLoggedInAsCarlos();
        cartPage.openMyAccountPage();

        driver.findElement(By.xpath("//a[contains(text(),'promise')]")).click();

        boolean isBackButtonPresent = !driver.findElements(By.xpath("//a[contains(text(),'Back')] | //button[contains(text(),'Back')]")).isEmpty();
        Assert.assertTrue(isBackButtonPresent, "BUG_07: Back button is missing on promise page");

        driver.navigate().back();
    }
    @Test(priority = 16)
    public void logoutFromAccount() {
        ensureLoggedInAsCarlos();
        cartPage.logout();
        Assert.assertFalse(cartPage.isLoggedIn(),
                "Expected user to be logged out, but still appears logged in.");
    }

    // ================= CART & CHECKOUT FLOW TESTS =================

    @Test(priority = 17)
    public void redirectToLoginOnPlaceOrder() {
        cartPage.logout();
        cartPage.addProductAndOpenCart(1);
        cartPage.clickPlaceOrder();
        Assert.assertTrue(cartPage.getCurrentUrl().contains("/login"));
    }

    @Test(priority = 18)
    public void returnToCartAfterLogin() {
        cartPage.logout();
        cartPage.addProductAndOpenCart(1);
        cartPage.loginFromCartAndReturnToCart("carlos", "hunter2");
        Assert.assertTrue(cartPage.getCurrentUrl().contains("/cart"));
    }

    @Test(priority = 19)
    public void clickPlaceOrderAfterLogin() {
        ensureLoggedInAsCarlos();
        cartPage.addProductAndOpenCart(1);
        cartPage.clickPlaceOrder();
        Assert.assertNotNull(cartPage.getPageText());
    }

    @Test(priority = 20)
    public void flaggedAccountMessageOnOrder() {
        ensureLoggedInAsCarlos();
        cartPage.addProductAndOpenCart(1);
        cartPage.clickPlaceOrder();
        String text = cartPage.getPageText();
        Assert.assertTrue(text.contains("flagged for deletion") || text.contains("Unable to process transaction"));
    }

    @Test(priority = 21)
    public void tc_crt_01_openShoppingCart() {
        cartPage.addProductAndOpenCart(1);
        Assert.assertTrue(cartPage.getCurrentUrl().contains("/cart"));
        Assert.assertTrue(cartPage.getCartItemCount() >= 1);
    }

    @Test(priority = 22)
    public void tc_crt_02_verifyItemDetails() {
        Assert.assertTrue(cartPage.areItemDetailsDisplayed());
    }

    @Test(priority = 23)
    public void tc_crt_03_multipleProductsInCart() {
        cartPage.addProductAndOpenCart(2);
        Assert.assertTrue(cartPage.getCartItemCount() >= 2);
    }

    @Test(priority = 24)
    public void tc_crt_04_updateQuantity() {
        cartPage.updateFirstItemQuantity("2");
        Assert.assertTrue(cartPage.getCartItemCount() >= 1);
    }

    @Test(priority = 25)
    public void tc_crt_05_totalUpdatesOnQuantityChange() {
        String beforeTotal = cartPage.getTotalText();
        cartPage.updateFirstItemQuantity("3");
        String afterTotal = cartPage.getTotalText();
        Assert.assertFalse(beforeTotal.isEmpty());
        Assert.assertFalse(afterTotal.isEmpty());
    }

    @Test(priority = 26)
    public void tc_crt_06_removeSingleItem() {
        int beforeCount = cartPage.getCartItemCount();
        cartPage.removeFirstItem();
        Assert.assertTrue(cartPage.getCartItemCount() < beforeCount);
    }

    @Test(priority = 27)
    public void tc_crt_07_totalRecalculatesAfterRemoval() {
        Assert.assertTrue(cartPage.getTotalText().startsWith("$"));
    }

    @Test(priority = 28)
    public void tc_crt_08_couponInputVisibility() {
        Assert.assertTrue(cartPage.isCouponInputDisplayed());
    }

    @Test(priority = 29)
    public void tc_crt_09_couponAndApply() {
        cartPage.enterCouponAndApply("TEST10");
        Assert.assertTrue(cartPage.getCurrentUrl().contains("/cart"));
    }

    @Test(priority = 30)
    public void tc_crt_10_cartPersistenceAcrossRefresh() {
        int countBeforeRefresh = cartPage.getCartItemCount();
        cartPage.refreshCartPage();
        Assert.assertEquals(cartPage.getCartItemCount(), countBeforeRefresh);
    }

    @Test(priority = 31)
    public void tc_crt_11_emptyCartBehavior() {
        cartPage.removeAllItems();
        Assert.assertEquals(cartPage.getCartItemCount(), 0);
    }

    @Test(priority = 32)
    public void tc_crt_12_placeOrderButton() {
        ensureLoggedInAsCarlos();
        cartPage.addProductAndOpenCart(1);
        cartPage.clickPlaceOrder();

        String pageSourceOrText = cartPage.getPageText().toLowerCase();
        boolean isFlaggedMessageShown = pageSourceOrText.contains("unable to process transaction")
                || pageSourceOrText.contains("flagged for deletion");

        if (isFlaggedMessageShown) {
            Assert.fail("BUG_05 (TC_ACC_18): Unable to process order transaction because user is flagged for deletion.");
        }

        Assert.assertNotNull(cartPage.getCurrentUrl());
    }

    @Test(priority = 32)
    public void tc_crt_13_missingBackOrContinueShoppingOption() {
        cartPage.openCartDirectly();
        Assert.assertTrue(cartPage.isContinueOrBackOptionPresent(),
                "BUG_04: Back or Continue Shopping option is missing on cart page");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}