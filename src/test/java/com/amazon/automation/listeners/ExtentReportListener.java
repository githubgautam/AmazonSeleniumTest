package com.amazon.automation.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.*;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * TestNG Listener for generating ExtentReports HTML test reports
 */
public class ExtentReportListener implements ITestListener, ISuiteListener {
    
    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    private static String reportPath;
    
    @Override
    public void onStart(ISuite suite) {
        String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        reportPath = "test-reports/ExtentReport_" + timestamp + ".html";
        
        // Create reports directory if it doesn't exist
        new File("test-reports").mkdirs();
        
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
        
        // Configure report
        sparkReporter.config().setDocumentTitle("Amazon Selenium Test Report");
        sparkReporter.config().setReportName("Amazon.com Automated Test Results");
        sparkReporter.config().setTheme(Theme.STANDARD);
        sparkReporter.config().setTimeStampFormat("MMM dd, yyyy HH:mm:ss");
        
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        
        // Add system information
        extent.setSystemInfo("Application", "Amazon.com");
        extent.setSystemInfo("Environment", "Production");
        extent.setSystemInfo("User", System.getProperty("user.name"));
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("Java Version", System.getProperty("java.version"));
        extent.setSystemInfo("Browser", "Chrome");
    }
    
    @Override
    public void onFinish(ISuite suite) {
        if (extent != null) {
            extent.flush();
            System.out.println("\n==============================================");
            System.out.println("HTML Test Report Generated:");
            System.out.println(new File(reportPath).getAbsolutePath());
            System.out.println("==============================================\n");
        }
    }
    
    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();
        
        ExtentTest extentTest = extent.createTest(testName, description);
        extentTest.assignCategory(result.getTestClass().getName());
        test.set(extentTest);
        
        test.get().log(Status.INFO, "Test started: " + testName);
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().log(Status.PASS, "Test passed: " + result.getMethod().getMethodName());
        test.get().pass("Test execution completed successfully");
    }
    
    @Override
    public void onTestFailure(ITestResult result) {
        test.get().log(Status.FAIL, "Test failed: " + result.getMethod().getMethodName());
        test.get().fail(result.getThrowable());
    }
    
    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().log(Status.SKIP, "Test skipped: " + result.getMethod().getMethodName());
        test.get().skip(result.getThrowable());
    }
    
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        test.get().log(Status.WARNING, "Test failed but within success percentage: " + 
                      result.getMethod().getMethodName());
    }
}
