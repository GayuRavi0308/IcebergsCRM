package org.Pages;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class LoginPage {

	    public final WebElement loginsuccessful = null;

		public WebDriver driver;

	    @FindBy(xpath = "//input[@type='email']")
		public WebElement userEmail;

	    @FindBy(xpath = "//input[@type='password']")
	    private WebElement password;

	    @FindBy(xpath = "//button[text()='Log In ']")
	    private WebElement submitBtn;

//	    @FindBy(xpath = "//h2[contains(text(),'Login Failed')]")
//		public WebElement loginFailMessage;
//
//	    @FindBy(xpath = "//h2[contains(text(),'Login Successful')]")
//		public WebElement loginSuccessMessage;
//
//	    @FindBy(xpath = "//span[text()='Email is required']")
//		public WebElement emailRequired;
//
//	    @FindBy(xpath = "//span[text()='Password is required']")
//	    private WebElement passwordRequired;
//
//	    @FindBy(xpath = "//span[@class='pwd-toggle-text text-sm']")
//	    private WebElement eyeIcon;
//
//	    @FindBy(xpath = "//a[contains(text(),'Forgot your password?')]")
//	    private WebElement forgotPasswordLink;
//
//	    @FindBy(xpath = "//h3[contains(text(),'Reset Your Password')]")
//	    private WebElement resetPasswordPageHeader;
//
//	    @FindBy(xpath = "//a[contains(text(),'Sign Up')]")
//	    private WebElement signUpLink;
//
//	    @FindBy(xpath = "//span[@class='site-brand-text text-outerspace']")
//	    private WebElement logo;

	    public LoginPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    // -------- Actions --------
	    public void enterEmail(String email) {
	        userEmail.clear();
	        userEmail.sendKeys(email);
	    }

	    public void enterPassword(String pwd) {
	        password.clear();
	        password.sendKeys(pwd);
	    }

	    public void clickSignin() {
	        submitBtn.click();
	    }


//	    public void clickEyeIcon() {
//	        eyeIcon.click();
//	    }
//
//	    public void clickForgotPassword() {
//	        forgotPasswordLink.click();
//	    }
//
//	    public void clickSignUp() {
//	        signUpLink.click();
//	    }
//
//	    public void clickLogo() {
//	        logo.click();
//	    }
//
//	    // -------- Getters --------
//	    public String getPasswordFieldType() {
//	        return password.getAttribute("type");
//	    }
//
//	    public boolean isLoginFailedDisplayed() {
//	        return loginFailMessage.isDisplayed();
//	    }
//
//	    public boolean isLoginSuccessDisplayed() {
//	        return loginSuccessMessage.isDisplayed();
//	    }
//
//	    public boolean isEmailRequiredDisplayed() {
//	        return emailRequired.isDisplayed();
//	    }
//
//	    public boolean isPasswordRequiredDisplayed() {
//	        return passwordRequired.isDisplayed();
//	    }
//
//	    public boolean isResetPasswordHeaderDisplayed() {
//	        return resetPasswordPageHeader.isDisplayed();
//	    }
	}
