package pageObjects;


import java.util.List;

import org.openqa.selenium.WebElement;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class ProductPage extends BasePage {

    public ProductPage(AndroidDriver driver) {
        super(driver);
    }

    // ================= LOCATORS =================

    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.androidsample.generalstore:id/toolbar_title\")")
    WebElement productPageTitle;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/productName")
    List<WebElement> items;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/productAddCart")
    List<WebElement> addToCartButtons;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/appbar_btn_cart")
    WebElement viewCart;


    // ================= ACTIONS =================

    // Get Product Page Title
    public String getProductPageTitle() {
        return productPageTitle.getText();
    }

    // Add Jordan 6 Rings to Cart
    public void clickAddToCart() {

        System.out.println("Total products found: " + items.size());
        System.out.println("Total Add to Cart buttons found: " + addToCartButtons.size());

        boolean productFound = false;

        for (int i = 0; i < items.size(); i++) {

            String productName = items.get(i).getText();

            System.out.println("Product: " + productName);

            if (productName.equalsIgnoreCase("Jordan 6 Rings")) {

                productFound = true;

                System.out.println("Jordan 6 Rings found at index: " + i);

                if (i < addToCartButtons.size()) {

                    addToCartButtons.get(i).click();

                    System.out.println("Jordan 6 Rings added to cart successfully!");

                    return;

                } else {

                    throw new RuntimeException(
                            "Add to Cart button not available for Jordan 6 Rings. Index: " + i);
                }
            }
        }

        if (!productFound) {
            throw new RuntimeException("Jordan 6 Rings product not found!");
        }
    }

    // Click View Cart
    public void clickViewCart() {
        viewCart.click();
    }

}