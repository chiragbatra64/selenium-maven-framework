package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Base.BaseDriver;
import Pages.LoginPage;
import utils.ConfigReader;
import utils.ExcelUtil;
import utils.TotpUtil;

public class LoginTests extends BaseDriver {
	
	@Test(priority = 2)
	public void validUserCanLogin() {
		LoginPage loginPage = new LoginPage();
		loginPage.loginFull(ConfigReader.get("clientId"), ConfigReader.get("password"), ConfigReader.get("totp.secret"), driver);
		Assert.assertTrue(loginPage.isLoggedIn(driver), "Not logged in");
	}
	
	@Test(priority=1)
	public void checkCreateAccount() {
//		driver.get(ConfigReader.get("testing.url"));
		LoginPage loginPage = new LoginPage();
		Assert.assertTrue(loginPage.createAccountCheck(driver), "Create Account Link is Wrong");
	}
	
//	@DataProvider(name = "logInData")
//	public Object[][] getLoginData(){
//		Object[][] data = ExcelUtil.getExcelData("LoginUsersData", "Login");
//
//	    for (Object[] row : data) {
//	        System.out.println(
//	            row[0] + " | " +
//	            row[1] + " | " +
//	            row[2] + " | " +
//	            row[3] + " (" + row[3].getClass() + ")"
//	        );
//	    }
//		return ExcelUtil.getExcelData("LoginUsersData", "Login");
//	}
//	
//	@Test(dataProvider = "logInData")
//	public void testMultipleLogins(String clientId, String password, String totpKey, String shouldLoginIn) {
//		boolean expected = Boolean.parseBoolean(shouldLoginIn.trim());
//		LoginPage loginPage = new LoginPage();
//		System.out.println(clientId + " " + password + " " + totpKey + " " + shouldLoginIn);
//		loginPage.loginFull(clientId, password, totpKey, driver);
//	}

}
