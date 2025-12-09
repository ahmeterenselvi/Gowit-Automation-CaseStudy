package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import pages.locators.CartPageLocators;

public class CartPage {
    private final Page page;

    public CartPage(Page page) {
        this.page = page;
    }

    /**
     * Sepet tablosunun (tbody) yüklenmesini bekler.
     */
    public void waitForCartToLoad() {
        page.waitForSelector(CartPageLocators.CART_TABLE_BODY);
    }

    /**
     * Sepetteki ürün satır sayısını döndürür.
     * @return Satır sayısı (int).
     */
    public int getCartRowCount() {
        return page.locator(CartPageLocators.CART_ROWS).count();
    }

    /**
     * Belirtilen ürün isminin sepetteki hücrelerde geçip geçmediğini kontrol eder.
     * @param productName Kontrol edilecek ürün adı.
     * @return Ürün listede varsa true döner.
     */
    public boolean isProductInCart(String productName) {
        return page.locator(CartPageLocators.CART_CELLS)
                .filter(new Locator.FilterOptions().setHasText(productName))
                .first().isVisible();
    }

    /**
     * Belirtilen fiyatın sepetteki hücrelerde geçip geçmediğini kontrol eder.
     * @param price Kontrol edilecek fiyat (örn: "790").
     * @return Fiyat listede varsa true döner.
     */
    public boolean isPriceInCart(String price) {
        return page.locator(CartPageLocators.CART_CELLS)
                .filter(new Locator.FilterOptions().setHasText(price))
                .first().isVisible();
    }
}