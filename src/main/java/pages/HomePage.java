package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import pages.locators.HomePageLocators;

public class HomePage {
    private final Page page;

    public HomePage(Page page) {
        this.page = page;
    }

    /**
     * Ana sayfaya navigasyon işlemini gerçekleştirir.
     * @param url Hedef URL adresi.
     */
    public void navigateTo(String url) {
        page.navigate(url);
    }

    /**
     * Belirtilen kategori ismine tıklar.
     * @param categoryName Tıklanacak kategorinin adı (örn: "Laptops").
     */
    public void clickCategory(String categoryName) {
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(categoryName)).click();
    }

    /**
     * Header bölümündeki 'Cart' linkine tıklar ve sepet sayfasına yönlendirir.
     */
    public void navigateToCart() {
        page.locator(HomePageLocators.CART_HEADER_LINK).click();
    }

    /**
     * Ürün listesinin DOM üzerinde yüklenmesini bekler.
     * Ağ gecikmeleri veya asenkron yüklemeler için gereklidir.
     */
    public void waitForProductsToLoad() {
        page.locator(HomePageLocators.PRODUCT_CONTAINER).first()
                .waitFor(new Locator.WaitForOptions().setTimeout(5000));
    }

    /**
     * Tüm sayfalarda (pagination) gezinerek belirtilen ürünü arar ve tıklar.
     * Ürün bulunursa döngü sonlanır.
     *
     * @param productName Aranacak ve tıklanacak ürünün tam adı.
     * @return Ürün bulunup tıklandıysa true, tüm sayfalar taranıp bulunamadıysa false döner.
     */
    public boolean findAndClickProduct(String productName) {
        int pageIndex = 1;

        while (true) {
            System.out.println("Sayfa " + pageIndex + " taranıyor...");
            waitForProductsToLoad();

            if (clickProductIfVisible(productName)) {
                System.out.println("Ürün başarıyla bulundu ve tıklandı: " + productName);
                return true;
            }

            if (!goToNextPageIfExists()) {
                System.out.println("Tüm sayfalar tarandı, ürün bulunamadı: " + productName);
                return false;
            }
            pageIndex++;
        }
    }

    // ---------------- PRIVATE HELPER METHODS ----------------

    /**
     * Mevcut sayfada ürünün görünür olup olmadığını kontrol eder ve görünürse tıklar.
     */
    private boolean clickProductIfVisible(String productName) {
        Locator product = page.locator(HomePageLocators.PRODUCT_LINK)
                .filter(new Locator.FilterOptions().setHasText(productName));

        if (product.count() > 0 && product.isVisible()) {
            product.click();
            return true;
        }
        return false;
    }

    /**
     * 'Next' (Sonraki Sayfa) butonu varsa tıklar.
     * @return Buton görünür ve tıklanabilir durumdaysa true, aksi halde false.
     */
    private boolean goToNextPageIfExists() {
        Locator nextButton = page.locator(HomePageLocators.NEXT_PAGE_BUTTON);
        if (nextButton.isVisible()) {
            nextButton.click();
            page.waitForTimeout(300);
            return true;
        }
        return false;
    }
}