package pages;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class ProductsPage {
    private final Page page;
    public final Locator title;
    public final Locator cartBadge;
    private final Locator backpackAddToCart;

    public ProductsPage(Page page) {
        this.page = page;
        this.title = page.locator(".title");
        this.cartBadge = page.locator(".shopping_cart_badge");
        this.backpackAddToCart = page.locator("[data-test='add-to-cart-sauce-labs-backpack']");
    }

    public void addItemToCart() {
        backpackAddToCart.click();
    }
}