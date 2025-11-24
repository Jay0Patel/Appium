package testCases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import baseSetup.BaseClass;
import pages.OnboardingUser;

public class OnBoardingTest extends BaseClass {
	private OnboardingUser Ob;

	@BeforeMethod
	public void setUp() {
		// Code to test onboarding
		Ob = new OnboardingUser(driver);
	}

	@Test
	public void onboarding_testcase1() {
		Ob.LandingPage();
		Ob.LoginPage();
	}
}
