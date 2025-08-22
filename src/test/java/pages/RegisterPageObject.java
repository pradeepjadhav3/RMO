package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPageObject {
    WebDriver driver;

    public RegisterPageObject(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
	@FindBy(xpath = "//span[text()=' Login ']")
	WebElement loginclick;
	
	@FindBy(xpath = "//span[text()='Register']")
	WebElement registerLink;
	
    @FindBy(xpath = "//input[@formcontrolname='firstName']")
    WebElement firstName;

    @FindBy(xpath = "//input[@formcontrolname='lastName']")
    WebElement lastName;

    @FindBy(xpath = "//input[@formcontrolname='userName']")
    WebElement userName;

    @FindBy(xpath = "//input[@formcontrolname='password']")
    WebElement password;

    @FindBy(xpath = "//input[@formcontrolname='confirmPassword']")
    WebElement confirmPassword;

    @FindBy(xpath = "//input[@value='Male']")
    WebElement genderMale;

    @FindBy(xpath = "//input[@value='Female']")
    WebElement genderFemale;

    @FindBy(xpath = "//button[normalize-space()='Register']")
    WebElement registerBtn;

    public void register(String fname, String lname, String uname, String pwd, String cpwd, String gender) {
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	loginclick.click();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	registerBtn.click();
   
    	firstName.sendKeys(fname);
        lastName.sendKeys(lname);
        userName.sendKeys(uname);
        password.sendKeys(pwd);
        confirmPassword.sendKeys(cpwd);

        if (gender.equalsIgnoreCase("male")) {
            genderMale.click();
        } else if (gender.equalsIgnoreCase("female")) {
            genderFemale.click();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }

    //  Assert.assertTrue(false);
    }

    public boolean isRegisterButtonDisplayed() {
        return registerBtn.isDisplayed();
    }
}
