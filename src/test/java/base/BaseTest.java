package base;

import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import config.ConfigReader;
import factory.DriverFactory;

public class BaseTest {

	public WebDriver driver;
	public Properties prop;

	@BeforeMethod
	public void setUp() {
		ConfigReader configReader = new ConfigReader();
		prop = configReader.init_prop();

		String browser = prop.getProperty("browser").trim();
		String url = prop.getProperty("url").trim();

		driver = DriverFactory.init_driver(browser);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
}
