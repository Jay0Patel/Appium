package baseSetup;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class BaseClass {

	protected static AndroidDriver driver;

	@BeforeClass
	public void appiumSetUp() {
		// Code to initialize the AndroidDriver
		try {
			UiAutomator2Options Options = new UiAutomator2Options();
			Options.setPlatformName("Android");
			Options.setDeviceName("emulator-5554");
			Options.setPlatformVersion("11");
			Options.setAutomationName("UiAutomator2");
			Options.setApp(System.getProperty("user.dir") + "/src/main/java/apps/Taskito.apk");
			driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), Options);
		} catch (MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@AfterClass
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

	public static void takeScreenshot() {
		try {
			File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			String currentDir = System.getProperty("user.dir") + "/build/screenshots/";
			FileUtils.copyFile(scrFile, new File(currentDir + System.currentTimeMillis() + ".png"));
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

}