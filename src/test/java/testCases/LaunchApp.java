package testCases;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import testBase.BaseClass;

public class LaunchApp extends BaseClass {
	@Test(groups = {"smoke", "regression"})
	public void LaunchAppTest() {
		HomePage hp = new HomePage(driver);
		String homePage = hp.verifyHomePage();
		System.out.println(homePage);
		Assert.assertEquals(homePage, "Enter name here");

	}
}
