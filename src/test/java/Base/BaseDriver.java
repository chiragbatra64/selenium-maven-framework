package Base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ConfigReader;
import utils.WebDriverUtil;

public class BaseDriver {
	protected WebDriver driver;
	
	@BeforeClass
	public void setup() {
		WebDriverUtil.initDriver(ConfigReader.get("browser"));
		driver = WebDriverUtil.getDriver();
		driver.get(ConfigReader.get("testing.url"));
	}
	
//	@AfterClass
//	public void tearDown() {
//		if(driver != null) {
//			driver.quit();
//		}
//	}
}
