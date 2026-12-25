package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    private static ExtentReports reports;

    public static ExtentReports getReportObject() {
        if (reports == null) {
            ExtentSparkReporter reporter = new ExtentSparkReporter(System.getProperty("user.dir") + "//reports//index.html");
            reports = new ExtentReports();
            reporter.config().setReportName("Automation Results");
            reporter.config().setDocumentTitle("Test Results");
            reports.attachReporter(reporter);
            reports.setSystemInfo("Tester", "Savita R K");
        }
        return reports;
    }
}
