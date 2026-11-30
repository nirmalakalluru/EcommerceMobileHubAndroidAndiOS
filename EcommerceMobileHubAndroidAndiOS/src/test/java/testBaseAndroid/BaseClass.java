package testBaseAndroid;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class BaseClass 
{
	public AndroidDriver driver;
	
	@BeforeClass
	@Parameters({ "deviceName", "systemPort" })
	public void ConfigureAppium(String dn, String sysPort) throws MalformedURLException, URISyntaxException
	{
	UiAutomator2Options options = new UiAutomator2Options();
	options.setSystemPort(Integer.parseInt(sysPort));
	//options.setDeviceName("emulator-5554");
	options.setDeviceName(dn);
	options.setApp("/Users/nirmala/Workspaces/Oct2026Batch/AppiumV01/src/test/java/resources/General-Store.apk");
	
	driver  = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	}
	
	@AfterClass
	public void tearDown()
	{
		driver.quit();
       
		}
}
