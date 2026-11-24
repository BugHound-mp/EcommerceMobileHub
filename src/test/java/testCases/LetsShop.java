package testCases;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

import pageObjects.HomePage;
import pageObjects.ProductPage;

import testBase.BaseClass;

public class LetsShop extends BaseClass {
	@Test(groups = {"smoke", "regression"})
	public void LetsShopTest() {
		HomePage hp = new HomePage(driver);
		hp.enterName();
		hp.clickLetsShop();
		ProductPage pp = new ProductPage(driver);
		String products = pp.getProductPageTitle();
		System.out.println(products);
		Assert.assertEquals(products, "Products");
	}

}



