package pages;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CheckoutPage {
    private final Page page;
    private final Locator cartLink;
    private final Locator checkoutButton;
    private final Locator firstNameInput;
    private final Locator lastNameInput;
    private final Locator postalCodeInput;
    private final Locator continueButton;
    private final Locator finishButton;
    public final Locator completeHeader;

    public CheckoutPage(Page page) {
        this.page = page;
        this.cartLink = page.locator(".shopping_cart_link");
        this.checkoutButton = page.locator("[data-test='checkout']");
        this.firstNameInput = page.locator("[data-test='firstName']");
        this.lastNameInput = page.locator("[data-test='lastName']");
        this.postalCodeInput = page.locator("[data-test='postalCode']");
        this.continueButton = page.locator("[data-test='continue']");
        this.finishButton = page.locator("[data-test='finish']");
        this.completeHeader = page.locator(".complete-header");
    }

    public void goToCartAndCheckout() {
        cartLink.click();
        checkoutButton.click();
    }

    public void fillCheckoutDetails(String firstName, String lastName, String zip) {
        firstNameInput.fill(firstName);
        lastNameInput.fill(lastName);
        postalCodeInput.fill(zip);
        continueButton.click();
    }

    public void finishOrder() {
        finishButton.click();
    }
}