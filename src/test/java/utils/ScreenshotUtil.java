package utils;

import java.io.File;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {

    public static String captureScreenshot(WebDriver driver, String testName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

            String folderPath = "Screenshots";
            String fileName = testName + "_" + timestamp + ".jpg";
            File dest = new File(folderPath + File.separator + fileName);

            System.out.println(" Screenshot saving to: " + dest.getAbsolutePath());

            Files.createDirectories(dest.getParentFile().toPath()); // ensure folder exists
            Files.copy(src.toPath(), dest.toPath());

            System.out.println("Screenshot saved: " + dest.getAbsolutePath());

            return dest.getAbsolutePath();
        } catch (Exception e) {
            System.err.println(" Error taking screenshot: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}
