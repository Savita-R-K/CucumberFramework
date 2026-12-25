package steps;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utils.ExtentReportManager;
import utils.ExtentTestManager;

import java.util.Base64;

import static utils.DriverManager.*;
import static utils.PropertiesManager.*;

public class hooks {
    //  To initialize driver only for the particular tagged scenarios like only for UI => Before("@UI")
    @Before
    public void initTest(Scenario scenario) {
        initProp();
        initDriver();
        ExtentTest test = ExtentReportManager.getReportObject().createTest(scenario.getName());
        ExtentTestManager.setTest(test);
    }

    @After
    public void tearDown(Scenario scenario) {
        ExtentTest test = ExtentTestManager.getTest();
        try {
            if (getDriver() != null) {
                if (scenario.isFailed()) {
                    test.log(Status.FAIL, "Scenario Failed");
                    TakesScreenshot screenshot = (TakesScreenshot) getDriver();
                    byte[] screenshotBytes = screenshot.getScreenshotAs(OutputType.BYTES);
                    scenario.attach(screenshotBytes, "image/png", scenario.getName());
                    test.addScreenCaptureFromBase64String(Base64.getEncoder().encodeToString(screenshotBytes));
                } else {
                    test.log(Status.PASS, "Scenario Passed");
                }
            }
        } catch (Exception e) {
            test.log(Status.WARNING, "Error while capturing screenshot: " + e.getMessage());
        } finally {
            if (getDriver() != null) {
                getDriver().quit();
            }
            removeDriver();
            if (getPropRef() != null) {
                removePropRef();
            }
            ExtentTestManager.unload();
        }
    }
}
