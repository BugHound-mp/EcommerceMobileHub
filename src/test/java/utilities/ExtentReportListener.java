package utilities;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import testBase.BaseClass;

import com.aventstack.extentreports.ExtentTest;

public class ExtentReportListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {

        ExtentReportManager.setupExtentReport();
    }

    @Override
    public void onTestStart(ITestResult result) {

        ExtentReportManager.createTest(
                result.getMethod().getMethodName());

        ExtentReportManager.getTest()
                .info("Test execution started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        ExtentReportManager.getTest()
                .pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        ExtentTest test = ExtentReportManager.getTest();

        test.fail(result.getThrowable());

        try {

            // Get driver from test class
            BaseClass base = (BaseClass) result.getInstance();

            // Create screenshot folder
            String screenshotFolder = System.getProperty("user.dir")
                    + "/test-output/screenshots/";

            new File(screenshotFolder).mkdirs();

            // Generate unique screenshot name
            String timestamp = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

            String screenshotName =
                    result.getMethod().getMethodName() + "_" + timestamp + ".png";

            String screenshotPath = screenshotFolder + screenshotName;

            // Capture screenshot
            File source = ((TakesScreenshot) base.driver)
                    .getScreenshotAs(OutputType.FILE);

            // Save screenshot
            Files.copy(
                    source.toPath(),
                    new File(screenshotPath).toPath(),
                    StandardCopyOption.REPLACE_EXISTING);

            // Attach screenshot to Extent Report
            test.addScreenCaptureFromPath(screenshotPath);

            test.info("Screenshot captured successfully");

        } catch (Exception e) {

            test.warning("Unable to capture screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentReportManager.getTest()
                .skip("Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {

        ExtentReportManager.flushReport();
    }
}

