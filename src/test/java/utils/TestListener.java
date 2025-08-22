package utils;

import base.BaseTest;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class TestListener implements ITestListener {

    private static final ExtentReports extent = ExtentReportManager.getInstance();
    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        WebDriver driver = ((BaseTest) result.getInstance()).driver;  
        String path = ScreenshotUtil.captureScreenshot(driver, result.getMethod().getMethodName());
        test.get().log(Status.PASS, " Test Passed");
        test.get().addScreenCaptureFromPath(path);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = ((BaseTest) result.getInstance()).driver;  
        String path = ScreenshotUtil.captureScreenshot(driver, result.getMethod().getMethodName());
        test.get().log(Status.FAIL, "Test Failed: " + result.getThrowable());
        test.get().addScreenCaptureFromPath(path);
    }
    
    

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}
