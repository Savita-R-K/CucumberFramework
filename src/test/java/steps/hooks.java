package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import pages.LandingPage;
import utils.DriverManager;

import java.io.File;
import java.io.IOException;
import static utils.DriverManager.getDriver;
import static utils.PropertiesManager.getPropRef;
import static utils.PropertiesManager.initProp;

public class hooks {
    ThreadLocal<LandingPage> landingPage;

    @Before
    public void initTest() {
        initProp();
        DriverManager.initDriver();
    }

    @After
    public void tearDown() {
        if (getDriver() != null) {
            getDriver().quit();
        }
    }

    public static String getScreenshotPathForTest(
            String testCaseName, WebDriver driver)
            throws IOException {

        TakesScreenshot screenshot = (TakesScreenshot) driver;

        File src = screenshot.getScreenshotAs(OutputType.FILE);

        File dest = new File(
                System.getProperty("user.dir")
                        + "//reports//"
                        + testCaseName + "_"
                        + Thread.currentThread().getId()
                        + ".png");

        FileUtils.copyFile(src, dest);

        return dest.getAbsolutePath();
    }
}
