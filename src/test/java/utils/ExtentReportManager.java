package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {
    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
            String reportPath = System.getProperty("user.dir") + "/reports/ExtentReport.html";
            ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
            reporter.config().setReportName("RMO Application Testing Report");
            reporter.config().setDocumentTitle("Automation Report");

            extent = new ExtentReports();
            extent.attachReporter(reporter);
            extent.setSystemInfo("Project Name", "RMO");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Automation Tester", "Pradeep Jadhav");
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("OS", "Windows 11");
            //extent.setSystemInfo("Test Type", "Regression");
           // extent.setSystemInfo("Build", "v1.0.3");
           // extent.setSystemInfo("Execution Type", "CI - Jenkins");

        }
        return extent;
    }
}
