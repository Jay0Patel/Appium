package pages;

import java.time.Duration;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.support.PageFactory;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import elementsList.AllPageElemets;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.qameta.allure.Step;

public class OnboardingUser extends AllPageElemets {

	private AppiumDriver driver;
	private WebDriverWait wait;

	public OnboardingUser(AppiumDriver driver) {
		this.driver = driver;
		// Constructor code
		PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	}

	@Step("Navigate through landing page")
	public void LandingPage() {

		// Code to onboard a user
		wait.until(ExpectedConditions.elementToBeClickable(firstInfoText));
		if (firstInfoText.isDisplayed()) {
			System.out.println("First step is displayed");
		} else {
			System.out.println("First step is not displayed");
		}
		FirstNextBtn.click();
	}

	@Step("Verify and interact with login page")
	public void LoginPage() {
		wait.until(ExpectedConditions.elementToBeClickable(LoginBtn));
		assertTrue(LoginBtn.isDisplayed(), "Login button should be displayed.");
		LoginBtn.click();
		wait.until(ExpectedConditions.elementToBeClickable(EmailField));
		assertTrue(EmailField.isDisplayed(), "Email field should be displayed.");
		assertTrue(PasswordField.isDisplayed(), "Password field should be displayed.");
		assertTrue(LoginSubmitBtn.isDisplayed(), "Login submit button should be displayed.");
		assertTrue(PasswordEyeIcon.isDisplayed(), "Password eye icon should be displayed.");

	}

}