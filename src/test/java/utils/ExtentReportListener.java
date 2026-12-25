package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentReportListener implements ITestListener {
    ExtentReports reports =ExtentReportManager.getReportObject();
    ThreadLocal<ExtentTest> extentTest =new ThreadLocal<>();

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("Test skipped : "+result.getMethod().getMethodName());
        extentTest.get().log(Status.SKIP, "Test Skipped");
        extentTest.remove();
    }

    @Override
    public void onFinish(ITestContext context) {
        reports.flush();

    }
}
