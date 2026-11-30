package testCasesAndroid;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import pageObjectsAndroid.HomePage;
import pageObjectsAndroid.ProductPage;
import testBaseAndroid.BaseClass;

public class ValidateToastMessage extends BaseClass {
	@Test
	public void ValidateToastMessageTest() {
		HomePage hp = new HomePage(driver);
		hp.clickLetsShop();
		String msg = hp.getToastMsg();
		System.out.println(msg);
		Assert.assertEquals(msg, "Please enter your name");
	}

}
