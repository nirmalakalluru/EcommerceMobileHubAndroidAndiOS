package testCasesAndroid;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjectsAndroid.HomePage;
import testBaseAndroid.BaseClass;

public class LaunchApp extends BaseClass {
	@Test
	public void LaunchAppTest() {
		HomePage hp = new HomePage(driver);
		String homePage = hp.verifyHomePage();
		System.out.println(homePage);
		Assert.assertEquals(homePage, "Enter name here");

	}
}
