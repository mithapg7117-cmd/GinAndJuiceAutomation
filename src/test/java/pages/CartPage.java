package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // --- Account & Login Locators ---
    private By usernameInput = By.cssSelector("input[name='username']");
    private By passwordField = By.cssSelector("input[type='password'], input[placeholder='Password']");
    private By submitBtn = By.cssSelector("button[type='submit']");
    private By logoutLink = By.cssSelector("a[href='/logout']");
    private By firstOrderDetailsLink = By.cssSelector("section.order-history div.order-item a[href*='/order/details']");
    private By orderPaymentSection = By.cssSelector("div.order-payment");
    private By orderBillingSection = By.cssSelector("div.order-billing");
    private By orderShippingSection = By.cssSelector("div.order-shipping");
    private By promiseLink = By.partialLinkText("promise");

    // --- Cart Locators ---
    private By addToCartBtn = By.cssSelector("form#addToCartForm button[type='submit']");
    private By viewCartLink = By.cssSelector("span.view-cart-button a");
    private By cartItems = By.cssSelector("div.cart-item");
    private By itemImages = By.cssSelector("div.cart-item span.item-image");
    private By itemTitles = By.cssSelector("div.cart-item span.item-title");
    private By itemPrices = By.cssSelector("div.cart-item span.item-price");
    private By quantityDropdowns = By.cssSelector("div.cart-item select.product-quantity");
    private By removeButtons = By.cssSelector("div.cart-item span.remove-icon button[type='submit']");
    private By totalAmount = By.cssSelector("div.cart-order-section strong");
    private By couponInput = By.cssSelector("form#coupon-form input[name='coupon']");
    private By applyCouponBtn = By.cssSelector("form#coupon-form button[type='submit']");
    private By placeOrderBtn = By.cssSelector("form[action*='checkout'] button[type='submit']");
    private By continueShoppingBtn = By.xpath(
            "//a[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'continue shopping') or contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'back')] | //button[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'continue shopping') or contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'back')]");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ================= ACCOUNT & LOGIN METHODS =================

    public void openLoginPage() {
        driver.get("https://ginandjuice.shop/login");
        wait.until(ExpectedConditions.presenceOfElementLocated(usernameInput));
    }

    public boolean isUsernameFieldDisplayed() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(usernameInput)) != null;
    }

    public boolean isSubmitButtonEnabled() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(submitBtn)).isEnabled();
    }

    public void login(String username, String password) {
        try {
            if (username != null && !username.isEmpty()) {
                By anyUsername = By.cssSelector("input[name='username'], #usernameInput");
                WebElement user = wait.until(ExpectedConditions.presenceOfElementLocated(anyUsername));
                if (user.isDisplayed()) {
                    user.clear();
                    user.sendKeys(username);
                } else {
                    ((JavascriptExecutor) driver).executeScript(
                            "arguments[0].value = arguments[1];"
                            + "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));"
                            + "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
                            user, username);
                }
            }

            if (driver.findElements(passwordField).stream().noneMatch(WebElement::isDisplayed)) {
                WebElement firstBtn = wait.until(ExpectedConditions.elementToBeClickable(submitBtn));
                firstBtn.click();
            }

            if (password != null && !password.isEmpty()) {
                WebElement pass = new WebDriverWait(driver, Duration.ofSeconds(8))
                        .until(ExpectedConditions.visibilityOfElementLocated(passwordField));
                pass.clear();
                pass.sendKeys(password);

                WebElement secondBtn = wait.until(ExpectedConditions.elementToBeClickable(submitBtn));
                secondBtn.click();
            }

            new WebDriverWait(driver, Duration.ofSeconds(8))
                    .until(d -> !d.getCurrentUrl().toLowerCase().contains("/login"));
        } catch (Exception e) {
            System.out.println("Stayed on login. Body text: "
                    + driver.findElement(By.tagName("body")).getText().replaceAll("\\s+", " ").trim());
            System.out.println("Login exception: " + e.getMessage());
        }

        System.out.println("After login() URL: " + driver.getCurrentUrl());
    }

    public boolean isLoggedIn() {
        try {
            boolean hasLoggedInIcon = !driver.findElements(By.cssSelector("a.account-icon.is-logged-in")).isEmpty();
            boolean hasLoginLink = !driver.findElements(By.cssSelector("a[href='/login']")).isEmpty();
            return hasLoggedInIcon && !hasLoginLink;
        } catch (Exception e) {
            return false;
        }
    }

    public void logout() {
        List<WebElement> logoutEls = driver.findElements(logoutLink);
        if (!logoutEls.isEmpty()) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", logoutEls.get(0));
            new WebDriverWait(driver, Duration.ofSeconds(10)).until(d -> !isLoggedIn());
        }
    }

    public void openMyAccountPage() {
        By accountLink = By.cssSelector("a[href='/my-account']");
        if (!driver.findElements(accountLink).isEmpty()) {
            WebElement link = driver.findElement(accountLink);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true); arguments[0].click();", link);
        } else {
            driver.get("https://ginandjuice.shop/my-account");
        }

        new WebDriverWait(driver, Duration.ofSeconds(10)).until(d -> {
            String url = d.getCurrentUrl().toLowerCase();
            String body = d.findElement(By.tagName("body")).getText().toLowerCase();
            return url.contains("my-account")
                    || url.contains("account")
                    || body.contains("my account")
                    || body.contains("order details")
                    || body.contains("delivered");
        });
    }

    public boolean isOrderHistoryLoaded() {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(15)).until(d -> {
                String bodyText = d.findElement(By.tagName("body")).getText().toLowerCase();
                return bodyText.contains("order no")
                        || bodyText.contains("order details")
                        || bodyText.contains("delivered")
                        || bodyText.contains("sloe gin timer kit")
                        || bodyText.contains("order date");
            });
        } catch (Exception e) {
            System.out.println("Order history failed on URL: " + driver.getCurrentUrl());
            return false;
        }
    }

    public void openFirstOrderDetails() {
        wait.until(ExpectedConditions.elementToBeClickable(firstOrderDetailsLink)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderPaymentSection));
    }

    public boolean arePaymentAndTotalDisplayed() {
        String source = driver.getPageSource();
        return !driver.findElements(orderPaymentSection).isEmpty()
                && source.contains("Payment Method")
                && source.contains("Total");
    }

    public boolean areBillingAndShippingDisplayed() {
        return !driver.findElements(orderBillingSection).isEmpty()
                && !driver.findElements(orderShippingSection).isEmpty();
    }

    public void scrollToBottomAndClickPromiseLink() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(promiseLink));
        link.click();
    }

    // ================= CART METHODS =================

    public void addProductAndOpenCart(int productId) {
        driver.get("https://ginandjuice.shop/catalog/product?productId=" + productId);
        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
        wait.until(ExpectedConditions.elementToBeClickable(viewCartLink)).click();
        wait.until(ExpectedConditions.urlContains("/cart"));
    }

    public void openCartDirectly() {
        driver.get("https://ginandjuice.shop/catalog/cart");
    }

    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }

    public boolean areItemDetailsDisplayed() {
        return !driver.findElements(itemImages).isEmpty()
                && !driver.findElements(itemTitles).isEmpty()
                && !driver.findElements(itemPrices).isEmpty();
    }

    public void updateFirstItemQuantity(String qty) {
        List<WebElement> dropdowns = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(quantityDropdowns));
        new Select(dropdowns.get(0)).selectByVisibleText(qty);
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(quantityDropdowns));
    }

    public String getTotalText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(totalAmount)).getText().trim();
    }

    public void removeFirstItem() {
        List<WebElement> removes = driver.findElements(removeButtons);
        if (!removes.isEmpty()) {
            removes.get(0).click();
        }
    }

    public void removeAllItems() {
        while (!driver.findElements(removeButtons).isEmpty()) {
            driver.findElements(removeButtons).get(0).click();
        }
    }

    public boolean isCouponInputDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(couponInput)).isDisplayed();
    }

    public void enterCouponAndApply(String code) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(couponInput));
        input.clear();
        input.sendKeys(code);
        wait.until(ExpectedConditions.elementToBeClickable(applyCouponBtn)).click();
    }

    public void refreshCartPage() {
        driver.navigate().refresh();
    }

    public void clickPlaceOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderBtn)).click();
    }

    public void clickPlaceOrderOnCart() {
        clickPlaceOrder();
    }

    public void loginFromCartAndReturnToCart(String username, String password) {
        clickPlaceOrder();
        login(username, password);
        wait.until(ExpectedConditions.urlContains("/cart"));
    }

    public boolean isContinueOrBackOptionPresent() {
        return !driver.findElements(continueShoppingBtn).isEmpty();
    }

    // ================= COMMON HELPERS =================

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageText() {
        return driver.getPageSource();
    }
}