package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import pages.LandingPage;

import java.time.Duration;

public class DriverManager {

    private static final ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();

    public static void initDriver() {
        String selectedBrowser = System.getProperty("browser") != null
                ? System.getProperty("browser")
                : PropertiesManager.getProp("browser");

        if (selectedBrowser == null) {
            throw new RuntimeException("Browser is not configured");
        }

        if (selectedBrowser.toLowerCase().contains("chrome")) {
            ChromeOptions options = new ChromeOptions();
            if (selectedBrowser.toLowerCase().contains("headless")) {
                options.addArguments("--headless=new");
            }
            driver.set(new ChromeDriver(options));
        } else if (selectedBrowser.equalsIgnoreCase("edge")) {
            driver.set(new EdgeDriver());
        } else {
            throw new RuntimeException(
                    "Unsupported browser: " + selectedBrowser);
        }
        getDriver().manage().window().maximize();
        getDriver().manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(5));
    }

    public static WebDriver getDriver() {
        return driver.get();
    }


//    public static String getScreenshotPathForTest(
//            String testCaseName, WebDriver driver)
//            throws IOException {
//
//        TakesScreenshot screenshot = (TakesScreenshot) driver;
//
//        File src = screenshot.getScreenshotAs(OutputType.FILE);
//
//        File dest = new File(
//                System.getProperty("user.dir")
//                        + "//reports//"
//                        + testCaseName + "_"
//                        + Thread.currentThread().getId()
//                        + ".png");
//
//        FileUtils.copyFile(src, dest);
//
//        return dest.getAbsolutePath();
//    }
}
