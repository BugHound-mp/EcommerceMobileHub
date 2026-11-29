package testBase;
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
	
	@BeforeClass(alwaysRun=true)
	@Parameters({"udid", "systemPort"})
	public void ConfigureAppium(String udid, String sysPort)
	        throws MalformedURLException, URISyntaxException {

	    UiAutomator2Options options = new UiAutomator2Options();

	    options.setUdid(udid);
	    options.setDeviceName("Android Emulator");
	    options.setSystemPort(Integer.parseInt(sysPort));

	    options.setApp("C:/workspace/Oct2026Batch/General-Store.apk");

	    driver = new AndroidDriver(
	        new URI("http://127.0.0.1:4723").toURL(), options);

	    driver.manage().timeouts()
	        .implicitlyWait(Duration.ofSeconds(10));
	}
	
	@AfterClass
	
	public void tearDown()
	{
	    if (driver != null) {
	        driver.quit();
	    }
	}
		
       
		
}


