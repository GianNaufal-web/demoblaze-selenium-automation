package com.gianuas.testing.automation.tests;

import org.testng.annotations.Test;
import com.gianuas.testing.automation.pages.HomePage;
import com.gianuas.testing.automation.pages.CartPage;

public class AddToCartTest extends BaseTest {

    @Test
    public void TC_CART_001_AddProductToCart() {
        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.openFirstProduct();
        cartPage.addProductToCart();
        cartPage.openCart();
    }
}
