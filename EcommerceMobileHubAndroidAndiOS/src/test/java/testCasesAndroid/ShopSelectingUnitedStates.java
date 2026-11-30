package testCasesAndroid;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjectsAndroid.HomePage;
import pageObjectsAndroid.ProductPage;
import testBaseAndroid.BaseClass;

public class ShopSelectingUnitedStates extends BaseClass {
	@Test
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
