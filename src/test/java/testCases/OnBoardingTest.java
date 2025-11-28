package testCases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import baseSetup.BaseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import pages.OnboardingUser;

@Epic("Mobile Application Testing")
@Feature("User Onboarding")
public class OnBoardingTest extends BaseClass {
	private OnboardingUser Ob;

	@BeforeMethod
	public void setUp() {
		// Code to test onboarding
		Ob = new OnboardingUser(driver);
	}

	@Test(priority = 1)
	@Story("User completes onboarding flow")
	@Description("Verify user can navigate through landing page and reach login page")
	@Severity(SeverityLevel.CRITICAL)
	public void onboarding_testcase1() {
		Ob.LandingPage();
		Ob.LoginPage();
	}
}
