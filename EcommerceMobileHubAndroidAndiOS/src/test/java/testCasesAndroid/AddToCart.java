package testCasesAndroid;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import pageObjectsAndroid.CartPage;
import pageObjectsAndroid.HomePage;
import pageObjectsAndroid.ProductPage;
import testBaseAndroid.BaseClass;

public class AddToCart extends BaseClass {
	@Test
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
