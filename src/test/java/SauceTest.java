import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class SauceTest {
    Playwright playwright;
    Browser browser;
    BrowserContext context;
    Page page;

    @BeforeAll
    void launchBrowser() {
        playwright = Playwright.create();
        //lets set headless to false so you can watch it run
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
    }

    @AfterAll
    void closeBrowser() {
        playwright.close();
    }

    @BeforeEach
    void createContextAndPage() {
        context = browser.newContext();
        page = context.newPage();
    }

    @AfterEach
    void closeContext() {
        context.close();
    }

    // cart
    @Test
    void userCanLogInAndAddItemToCart() {
        LoginPage loginPage = new LoginPage(page);
        ProductsPage productsPage = new ProductsPage(page);

        loginPage.navigate();
        loginPage.login("standard_user", "secret_sauce");

        assertThat(productsPage.title).hasText("Products");
        productsPage.addItemToCart();
        assertThat(productsPage.cartBadge).hasText("1");
    }

    // the Bug
    @Test
    void negativeTestRemoveButtonFails() {
        LoginPage loginPage = new LoginPage(page);

        loginPage.navigate();
        loginPage.login("problem_user", "secret_sauce");

        page.locator("[data-test='add-to-cart-sauce-labs-onesie']").click();
        assertThat(page.locator(".shopping_cart_badge")).hasText("1");

        page.locator("[data-test='remove-sauce-labs-onesie']").click();
        assertThat(page.locator(".shopping_cart_badge")).hasText("1");
    }

    // Checkout
    @Test
    void completeCheckoutFlowSuccessfully() {
        LoginPage loginPage = new LoginPage(page);
        ProductsPage productsPage = new ProductsPage(page);
        CheckoutPage checkoutPage = new CheckoutPage(page);

        loginPage.navigate();
        loginPage.login("standard_user", "secret_sauce");
        productsPage.addItemToCart();

        checkoutPage.goToCartAndCheckout();
        checkoutPage.fillCheckoutDetails("Test", "User", "12345");
        checkoutPage.finishOrder();

        assertThat(checkoutPage.completeHeader).hasText("Thank you for your order!");
    }
}