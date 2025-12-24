package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseDriver;
import utils.ConfigReader;

public class TitleCheck extends BaseDriver {
	
	@Test
	public void verifyHomePageTitle() {
		System.out.println("URL: " + ConfigReader.get("testing.url"));
		driver.get(ConfigReader.get("testing.url"));
		String title = driver.getTitle();
		System.out.println("Title: " + title);
		Assert.assertTrue(title.equalsIgnoreCase("Share India"));
	}
	
}
