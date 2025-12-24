package Pages;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
import utils.ConfigReader;
import utils.TotpUtil;
import utils.Waits;
import utils.WebDriverUtil;

public class LoginPage {
//	private final WebDriver driver;
	
	private final By loginIdInput = By.xpath("//*[@id=\"mat-input-0\"]");
	private final By passwordInput = By.xpath("//*[@id=\"mat-input-2\"]");
	private final By totpInput = By.xpath("//*[@id=\"mat-input-3\"]");
	private final By anotherSessionPopUp=  By.xpath("//*[@id=\"mat-dialog-1\"]/app-active-session-dialog/div/h3");
	private final By riskDisclosurePopUp = By.xpath("//*[@id=\"cdk-overlay-2\"]");
	private final By createAccountLink = By.xpath("//*[@id=\"theme\"]/app-login/div/div/div/div[2]/div[1]/div/mat-card/div[2]/p/span");
	private final By loginButton1 = By.xpath("//*[@id=\"theme\"]/app-login/div/div/div/div[2]/div[1]/div/mat-card/div[1]/app-ucc-phone/div/form/div/button/span[1]/span");
	private final By loginButton2 = By.xpath("//*[@id=\"theme\"]/app-login/div/div/div/div[2]/div[1]/div/mat-card/div[1]/app-login-form/div/form/div/button/span[1]/div");
	private final By loginButton3 = By.xpath("//*[@id=\"theme\"]/app-login/div/div/div/div[2]/div[1]/div/mat-card/div[1]/app-pin-auth/div/form/button/span[1]/div/span");
	private final By proceedAnywayButton = By.xpath("//mat-dialog-container//button[contains(.,'Proceed')]");
	private final By riskDisclosureAcceptButton = By.xpath("//*[@id=\"mat-dialog-2\"]/app-risk-disclosure/div/button");
	
	public LoginPage enterLoginIdAndContinue(String clientId, WebDriver driver) {
		Waits.waitForVisible(loginIdInput).clear();
		Waits.waitForVisible(loginIdInput).sendKeys(clientId);
		Waits.waitForClickable(loginButton1).click();
		return this;
	}
	
	public LoginPage enterPasswordAndCotinue(String password, WebDriver driver) {
		Waits.waitForVisible(passwordInput).clear();
		Waits.waitForVisible(passwordInput).sendKeys(password);
		Waits.waitForClickable(loginButton2).click();
		return this;
	}
	
	public LoginPage enterTotpAndContinue(String totp, WebDriver driver) {
		Waits.waitForVisible(totpInput).clear();
		Waits.waitForVisible(totpInput).sendKeys(totp);
		Waits.waitForClickable(loginButton3).click();
		return this;
	}
	
	public LoginPage handleActiveSessionPopupIfPresent(WebDriver driver) {
		try {
			WebElement popup = Waits.waitForVisible(anotherSessionPopUp);
			WebElement proceedButton = Waits.waitForClickable(proceedAnywayButton);
			if(popup.isDisplayed()) {
				new Actions(driver).moveToElement(proceedButton).pause(Duration.ofMillis(200)).click().perform();
				((JavascriptExecutor) driver).executeScript(
			            "document.querySelectorAll('.cdk-overlay-backdrop, .cdk-overlay-pane')" +
			            ".forEach(e => e.remove());"
			        );
			}
			return this;
		} catch (Exception e) {
			System.out.println("Another Session popup didn't appear");
			return this;
		}
	}
	
	public LoginPage loginFull(String clientId, String password, String totpSecretKey, WebDriver driver) {
		enterLoginIdAndContinue(clientId, driver);
		enterPasswordAndCotinue(password, driver);
		enterTotpAndContinue(TotpUtil.getTotp(totpSecretKey), driver);
		handleActiveSessionPopupIfPresent(driver);
		return this;
	}
	
	public boolean createAccountCheck(WebDriver driver) {
		try {
			String parentWindow = driver.getWindowHandle();
			Waits.waitForVisible(createAccountLink).click();
			Waits.getWait().until(d -> d.getWindowHandles().size()>1);
			Set<String> handles = driver.getWindowHandles();
			for(String handle : handles) {
				if(!handle.equalsIgnoreCase(parentWindow)) {
					driver.switchTo().window(handle);
					break;
				}
			}
			boolean urlCheck = Waits.getUrl("rekyc");
			boolean titleCheck = driver.getTitle().contains("Onboarding");
			driver.switchTo().window(parentWindow);
			return titleCheck && urlCheck;
		} catch (Exception e) {
			return false;
		}
	}
	
	public boolean isLoggedIn(WebDriver driver) {
		try {
			Waits.waitForVisible(riskDisclosurePopUp);
			Waits.waitForClickable(riskDisclosureAcceptButton).click();
			return true;
		} catch (Exception e) {
			return false;
		}
	}
	
	
}
