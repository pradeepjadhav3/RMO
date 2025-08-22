package factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

	public static WebDriver driver;

	public static WebDriver init_driver(String browserName) {
		switch (browserName.toLowerCase()) {
		case "chrome":
			WebDriverManager.chromedriver().clearResolutionCache().setup();
			WebDriverManager.chromedriver().setup();
			//WebDriverManager.chromedriver().browserVersion("139.0.7258.139").setup();
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--remote-allow-origins=*");
			driver = new ChromeDriver(options);
//			System.setProperty("webdriver.chrome.driver", "drivers/mydriver. exe");
//			driver = new ChromeDriver();

			break;
		case "firefox":
			WebDriverManager.firefoxdriver().clearDriverCache().clearResolutionCache().setup();
			WebDriverManager.firefoxdriver().setup();
			ChromeOptions options1 = new ChromeOptions();
			options1.addArguments("--remote-allow-origins=*");
			driver = new ChromeDriver(options1);
			break;
		case "edge":
			WebDriverManager.edgedriver().clearDriverCache().clearResolutionCache().setup();
			WebDriverManager.edgedriver().setup();
			ChromeOptions options2 = new ChromeOptions();
			options2.addArguments("--remote-allow-origins=*");
			driver = new ChromeDriver(options2);
			break;

		default:
			System.out.println("Invalid browser name: " + browserName);
			throw new RuntimeException("Browser not supported");
		}
		return driver;
	}
}
