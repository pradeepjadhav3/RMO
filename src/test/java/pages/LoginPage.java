package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this); // Initialize elements
	}

	
	@FindBy(xpath = "//input[@type='email']")
	WebElement txtEmail;

	@FindBy(xpath = "//input[@type='password']")
	WebElement txtPassword;

	@FindBy(xpath = "//div[text()='Sign in']")
	WebElement btnSignIn;
		
	@FindBy(xpath="//div[@class='hidden md:block text-left']")
	WebElement loginWindowClick;
	
	@FindBy(xpath="//*[@id=\"root\"]/div/div[1]/div[2]/header/div/div[2]/div[2]/div/button")
	private WebElement signoutUser;
	
	@FindBy(xpath="//span[text()='RMO']")
	WebElement rmodisplay;
	
	@FindBy(xpath="")
	private WebElement loginErrorMessage;
	
	
//	public WebElement getLoginClick()
//	{
//		return loginclick;
//	}
//	
//	public WebElement getUserName()
//	{
//		return txtUsername;
//	}
//	
//	public WebElement getPassword()
//	{
//		return txtPassword;
//	}
//	
//	public WebElement getLoginBtn()
//	{
//		return btnLogin;
//	}
	

	public void loginToApp(String uname, String pwd) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		txtEmail.sendKeys(uname);
		txtPassword.sendKeys(pwd);
		btnSignIn.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	  // Login success check
    public boolean isLoginSuccessful() {
        try {
        	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
             wait.until(ExpectedConditions.visibilityOf(rmodisplay));
            return rmodisplay.isDisplayed();
        } catch (Exception e) {
            return false;
        }
        
        
}
    // Logout method
    public void logout() {
        try {
            if (loginWindowClick.isDisplayed()) {
            	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            	signoutUser.click();
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Error message check but error is not showing in UI
    public boolean isErrorMessageDisplayed() {
        try {
            return loginErrorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
