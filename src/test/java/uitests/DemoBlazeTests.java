package uitests;

import base.BaseUITest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DemoBlazeTests extends BaseUITest {

    private HomePage homePage;
    private ProductPage productPage;
    private CartPage cartPage;

    private static final String CATEGORY_LAPTOPS = "Laptops";
    private static final String TARGET_PRODUCT_NAME = "Sony vaio i5";
    private static final String PRODUCT_PRICE_DOLLAR = "$790";
    private static final String PRODUCT_PRICE_CART = "790";

    @BeforeEach
    public void setupPages() {
        homePage = new HomePage(page);
        productPage = new ProductPage(page);
        cartPage = new CartPage(page);
    }

    // ====================================================================
    //                     TEST CASE 1 – ÜRÜN DETAYI DOĞRULAMASI
    // ====================================================================
    @Test
    public void testCategoryAndProductDetail() {
        // 1. Kategori seçimi
        homePage.clickCategory(CATEGORY_LAPTOPS);

        // 2. Sayfalama (Pagination) dahil ürünü bulma ve tıklama
        boolean isProductFound = homePage.findAndClickProduct(TARGET_PRODUCT_NAME);
        assertTrue(isProductFound, "Hata: " + TARGET_PRODUCT_NAME + " ürünü listelerde bulunamadı!");

        // 3. Ürün detay sayfasındaki doğrulamalar
        assertEquals(TARGET_PRODUCT_NAME, productPage.getProductName(), "Ürün ismi detay sayfasında yanlış!");

        String priceText = productPage.getPriceText();
        assertTrue(priceText.contains(PRODUCT_PRICE_DOLLAR), "Fiyat hatalı! Beklenen: " + PRODUCT_PRICE_DOLLAR + ", Gelen: " + priceText);

        assertTrue(productPage.isAddToCartButtonVisible(), "'Add to cart' butonu görünür değil!");
    }

    // ====================================================================
    //               TEST CASE 2 – SEPETE EKLEME VE DOĞRULAMA
    // ====================================================================
    @Test
    public void testAddToCartAndVerifyCart() {
        // 1. Kategori ve Ürün Seçimi
        homePage.clickCategory(CATEGORY_LAPTOPS);
        boolean isProductFound = homePage.findAndClickProduct(TARGET_PRODUCT_NAME);
        assertTrue(isProductFound, "Hata: " + TARGET_PRODUCT_NAME + " ürünü bulunamadı, teste devam edilemiyor.");

        // 2. Alert (Dialog) Listener Tanımlama
        // 'Add to cart' butonuna basılınca çıkacak popup'ı yakalar.
        page.onceDialog(dialog -> {
            System.out.println("Popup Mesajı: " + dialog.message());
            assertEquals("Product added", dialog.message(), "Popup mesajı beklenen değerden farklı!");
            dialog.accept();
        });

        // 3. Sepete Ekleme
        productPage.clickAddToCart();

        // 4. Sepete Gitme
        homePage.navigateToCart();
        cartPage.waitForCartToLoad();

        // 5. Sepet Doğrulamaları
        assertTrue(cartPage.getCartRowCount() > 0, "Sepet boş görünüyor!");

        assertTrue(cartPage.isProductInCart(TARGET_PRODUCT_NAME),
                "Sepette " + TARGET_PRODUCT_NAME + " ürünü bulunamadı!");

        assertTrue(cartPage.isPriceInCart(PRODUCT_PRICE_CART),
                "Sepette beklenen fiyat (" + PRODUCT_PRICE_CART + ") bulunamadı!");
    }
}