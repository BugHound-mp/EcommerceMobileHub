package testCases;



import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import pageObjects.CartPage;
import pageObjects.HomePage;
import pageObjects.ProductPage;

import testBase.BaseClass;

public class AddToCart extends BaseClass {
	@Test(groups = {"regression"})
	public void AddToCartTest() throws InterruptedException {
		HomePage hp = new HomePage(driver);
		hp.enterName();
		hp.clickLetsShop();
		ProductPage pp = new ProductPage(driver);

		// Scroll to Jordan Rings
		pp.scrollToText("Jordan 6 Rings");
		pp.clickAddToCart();
		pp.clickViewCart();

		CartPage cp = new CartPage(driver);
		String lastPageProduct = cp.getAddedproductName();
		System.out.println(lastPageProduct);
		Assert.assertEquals(lastPageProduct, "Jordan 6 Rings");
	}

}
