package utilities;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public static void setupExtentReport() {

        if (extent == null) {

            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

            String reportPath = System.getProperty("user.dir")
                    + "/test-output/ExtentReport_" + timestamp + ".html";

            new File(System.getProperty("user.dir") + "/test-output")
                    .mkdirs();

            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter(reportPath);

            sparkReporter.config().setDocumentTitle("EcommerceMobileHub Automation Report");
            sparkReporter.config().setReportName("Appium Automation Test Results");

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);

            extent.setSystemInfo("Project", "EcommerceMobileHub");
            extent.setSystemInfo("Automation Tool", "Appium");
            extent.setSystemInfo("Platform", "Android");
            extent.setSystemInfo("Testing Framework", "TestNG");
        }
    }

    public static void createTest(String testName) {

        test.set(extent.createTest(testName));
    }

    public static ExtentTest getTest() {

        return test.get();
    }

    public static void flushReport() {

        if (extent != null) {
            extent.flush();
        }
    }
}

