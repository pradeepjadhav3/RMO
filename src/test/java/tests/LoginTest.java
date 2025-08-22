package tests;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.LoginPage;
import utils.ExcelUtils;
import utils.LoggerUtils;

public class LoginTest  extends BaseTest {

    
    @Test(priority=2,description="this test case used for checking valid username and password",dataProvider = "loginData", dataProviderClass = ExcelUtils.class)
    public void loginToApp(String username, String password) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginToApp(username, password);
        Assert.assertEquals(driver.getTitle(), "React App");
        LoggerUtils.info("User login succesfully");
        loginPage.logout();
        LoggerUtils.info("User logout succesfully");
        
    }    
    
    }
    

    