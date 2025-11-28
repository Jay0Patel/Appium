package elementsList;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class WebPageElements {

    // This class will hold all the web page elements locators
    // Example elements for a sample login page - customize with your actual web app
    // elements

    @FindBy(id = "user-name")
    protected WebElement usernameField;

    @FindBy(id = "password")
    protected WebElement passwordField;

    @FindBy(id = "login-button")
    protected WebElement loginButton;

    @FindBy(xpath = "//a[contains(text(),'Forgot Password')]")
    protected WebElement forgotPasswordLink;

    @FindBy(css = ".error-message")
    protected WebElement errorMessage;

    @FindBy(css = ".success-message")
    protected WebElement successMessage;

    @FindBy(id = "remember-me")
    protected WebElement rememberMeCheckbox;

    @FindBy(linkText = "Sign Up")
    protected WebElement signUpLink;

    @FindBy(className = "logout-btn")
    protected WebElement logoutButton;

    @FindBy(xpath = "//h1[@class='page-title']")
    protected WebElement pageTitle;

    @FindBy(id = "email")
    protected WebElement emailField;

    @FindBy(name = "submit")
    protected WebElement submitButton;
}
