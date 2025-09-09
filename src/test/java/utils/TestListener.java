package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.*;

import org.openqa.selenium.WebDriver;

public class TestListener implements ITestListener {
    ExtentReports extent = ExtentManager.getInstance();
    ExtentTest test;
    public static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName());
        extentTest.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        extentTest.get().log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        extentTest.get().fail(result.getThrowable());
        Object testClass = result.getInstance();
        WebDriver driver = ((stepDefinitions.BaseTest) testClass).driver;

        // Capture screenshot
        String path = ScreenshotUtil.takeScreenshot(driver, result.getMethod().getMethodName());
        extentTest.get().addScreenCaptureFromPath(path);
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}
