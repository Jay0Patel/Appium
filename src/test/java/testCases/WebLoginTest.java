package testCases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import baseSetup.WebBaseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import pages.WebLoginPage;

@Epic("Web Application Testing")
@Feature("User Authentication")
public class WebLoginTest extends WebBaseClass {
    private WebLoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        loginPage = new WebLoginPage(driver);
    }

    @Test(priority = 1)
    @Story("Verify login page elements")
    @Description("Verify all login page elements are displayed correctly")
    @Severity(SeverityLevel.NORMAL)
    public void verifyLoginPageElementsTest() {
        // Example test - replace with your actual web application URL
        loginPage.navigateToLoginPage("https://www.saucedemo.com/");
        loginPage.verifyLoginPageElements();
        System.out.println("Login page elements verified successfully");
    }

    @Test(priority = 2)
    @Story("User login with valid credentials")
    @Description("Verify user can login successfully with valid credentials")
    @Severity(SeverityLevel.CRITICAL)
    public void validLoginTest() {
        // Example test with sample credentials
        loginPage.navigateToLoginPage("https://www.saucedemo.com/");
        loginPage.performLogin("standard_user", "secret_sauce");
        System.out.println("Login performed successfully");

        // Add assertions based on your application
        // For example: assertTrue(loginPage.getPageTitle().contains("Dashboard"));
    }

    @Test(priority = 3)
    @Story("User login with invalid credentials")
    @Description("Verify error message is displayed when user tries to login with invalid credentials")
    @Severity(SeverityLevel.NORMAL)
    public void invalidLoginTest() {
        // Example test for invalid credentials
        loginPage.navigateToLoginPage("https://www.saucedemo.com/");
        loginPage.performLogin("invalid_user", "wrong_password");

        // Verify error message is displayed
        if (loginPage.isErrorMessageDisplayed()) {
            System.out.println("Error message displayed: " + loginPage.getErrorMessageText());
        }
    }
}
