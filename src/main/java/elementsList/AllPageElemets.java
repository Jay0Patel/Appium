package elementsList;

import org.openqa.selenium.WebElement;

import io.appium.java_client.pagefactory.AndroidFindBy;

public class AllPageElemets {

	// This class will hold all the page elements locators

	@AndroidFindBy(id = "com.fenchtose.reflog:id/info")
	protected WebElement firstInfoText;
	@AndroidFindBy(id = "com.fenchtose.reflog:id/cta_next")
	protected WebElement FirstNextBtn;
	@AndroidFindBy(id = "com.fenchtose.reflog:id/cta_login")
	protected WebElement LoginBtn;
	@AndroidFindBy(id = "com.fenchtose.reflog:id/cta_skip")
	protected WebElement SkipBtn;
	@AndroidFindBy(xpath = "//android.widget.Button[@text=\"Sign in with Google\"]")
	protected WebElement GoogleLoginBtn;
	@AndroidFindBy(id = "com.fenchtose.reflog:id/email")
	protected WebElement EmailField;
	@AndroidFindBy(id = "com.fenchtose.reflog:id/password")
	protected WebElement PasswordField;
	@AndroidFindBy(id = "com.fenchtose.reflog:id/create_cta")
	protected WebElement LoginSubmitBtn;
	@AndroidFindBy(id = "com.fenchtose.reflog:id/terms")
	protected WebElement TermsAndConditionAcceptBtn;
	@AndroidFindBy(id = "com.fenchtose.reflog:id/forgot_cta")
	protected WebElement ForgetPasswordLink;
	@AndroidFindBy(id = "com.fenchtose.reflog:id/text_input_end_icon")
	protected WebElement PasswordEyeIcon;
	@AndroidFindBy(xpath = "//android.widget.Button[@text='Add reminder']")
	protected WebElement AddReminderBtn;

}