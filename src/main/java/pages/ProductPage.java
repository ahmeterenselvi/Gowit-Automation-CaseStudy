package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import pages.locators.ProductPageLocators;

public class ProductPage {
    private final Page page;

    public ProductPage(Page page) {
        this.page = page;
    }

    /**
     * Ürün detay sayfasındaki ürün başlığını (H2) metin olarak döndürür.
     * @return Ürün adı.
     */
    public String getProductName() {
        return page.locator(ProductPageLocators.PRODUCT_NAME_HEADER).textContent();
    }

    /**
     * Ürün fiyat bilgisini içeren metni döndürür.
     * @return Fiyat metni (örn: "$790 * includes tax").
     */
    public String getPriceText() {
        return page.locator(ProductPageLocators.PRICE_CONTAINER).textContent();
    }

    /**
     * 'Add to cart' butonunun görünürlüğünü kontrol eder.
     * @return Buton görünür ise true, değilse false.
     */
    public boolean isAddToCartButtonVisible() {
        return page.getByRole(AriaRole.LINK,
                        new Page.GetByRoleOptions().setName(ProductPageLocators.ADD_TO_CART_BUTTON_NAME))
                .isVisible();
    }

    /**
     * 'Add to cart' butonuna tıklar.
     * Not: Bu işlem genellikle bir browser dialog (alert) tetikler.
     */
    public void clickAddToCart() {
        page.getByRole(AriaRole.LINK,
                        new Page.GetByRoleOptions().setName(ProductPageLocators.ADD_TO_CART_BUTTON_NAME))
                .click();
    }
}