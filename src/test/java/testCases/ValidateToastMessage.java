package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

import pageObjects.HomePage;
import pageObjects.ProductPage;

import testBase.BaseClass;

public class ValidateToastMessage extends BaseClass {
	@Test(groups = {"regression"})
	public void ValidateToastMessageTest() {
		HomePage hp = new HomePage(driver);
		hp.clickLetsShop();
		String msg = hp.getToastMsg();
		System.out.println(msg);
		Assert.assertEquals(msg, "Please enter your name");
	}

}


