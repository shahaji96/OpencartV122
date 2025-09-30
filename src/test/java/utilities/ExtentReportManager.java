package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.TestBaseClass;

public class ExtentReportManager implements ITestListener {
    public ExtentSparkReporter sparkReporter;
    public ExtentReports extent;
    public ExtentTest test;

    // Use ThreadLocal to manage the ExtentTest instance for parallel execution
    public static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();

    String repName;

    public void onStart(ITestContext testContext) {
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        repName = "Test-Report-" + timeStamp + ".html";

        // The path "\\reports\\" is generally a relative path to the project root.
        // It's correct for Maven/TestNG setups.
        sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir") + File.separator + "reports" + File.separator + repName);
        sparkReporter.config().setDocumentTitle("Test Automation Report");
        sparkReporter.config().setReportName("Functional Testing");
        sparkReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Application", "OpenCart");
        extent.setSystemInfo("Module", "Admin");
        extent.setSystemInfo("Sub Module", "Customers");
        extent.setSystemInfo("User", "Shahaji Jadhav");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("Operating System", System.getProperty("os.name"));
        extent.setSystemInfo("User Name", System.getProperty("user.name"));
    }

    public void onTestStart(ITestResult result) {
        // Correct way to initialize a test in a thread-safe way.
        test = extent.createTest(result.getName());
        extentTest.set(test);
    }

    public void onTestSuccess(ITestResult result) {
        // Get the thread-safe test instance.
        extentTest.get().log(Status.PASS, "Test Passed: " + result.getName());
    }

    public void onTestFailure(ITestResult result) {
        // Get the thread-safe test instance.
        extentTest.get().log(Status.FAIL, "Test Failed: " + result.getName());
        extentTest.get().log(Status.FAIL, "Failure Reason: " + result.getThrowable());

        try {
            // Your existing screenshot capture logic is fine.
            String imgPath = new TestBaseClass().captureScreen(result.getName());
            extentTest.get().addScreenCaptureFromPath(imgPath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void onTestSkipped(ITestResult result) {
        // Get the thread-safe test instance.
        extentTest.get().log(Status.SKIP, "Test Skipped: " + result.getName());
        extentTest.get().log(Status.SKIP, "Reason for skipping: " + result.getThrowable());
    }

    public void onFinish(ITestContext testContext) {
        extent.flush();
        File extentReport = new File(".\\reports\\" + repName);
        try {
            Desktop.getDesktop().browse(extentReport.toURI());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
