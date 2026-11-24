package testCases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.ProductPage;
import testBase.BaseClass;

public class ShopSelectingUnitedStates extends BaseClass {
	@Test(groups = {"smoke", "regression"})
	public void ShopSelectingUnitedStatesTest() {
		HomePage hp = new HomePage(driver);
		// String homePage = hp.verifyHomePage();
		hp.clickCountryDropdown();
		hp.scrollToTextAndClick("United States");
		hp.enterName();
		hp.clickLetsShop();
		ProductPage pp = new ProductPage(driver);
		String products = pp.getProductPageTitle();
		System.out.println(products);
		Assert.assertEquals(products, "Products");

	}
}
