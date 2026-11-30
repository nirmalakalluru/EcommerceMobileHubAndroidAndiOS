package testCasesiOS;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjectsiOS.HomePage;
import testBaseiOS.BaseClass;

public class LaunchApp extends BaseClass {

    @Test
    public void LaunchAppTest() {
        HomePage hp = new HomePage(driver);
        String homePage = hp.verifyHomePage();
        System.out.println(homePage);
        Assert.assertEquals(homePage, "Enter name here");
    }
}
