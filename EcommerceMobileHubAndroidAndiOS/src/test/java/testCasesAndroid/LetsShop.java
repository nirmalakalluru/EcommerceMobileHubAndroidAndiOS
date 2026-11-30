package testCasesAndroid;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import pageObjectsAndroid.HomePage;
import pageObjectsAndroid.ProductPage;
import testBaseAndroid.BaseClass;

public class LetsShop extends BaseClass {
	@Test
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
