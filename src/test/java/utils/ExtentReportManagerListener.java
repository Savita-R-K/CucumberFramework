package utils;

import org.testng.IExecutionListener;

public class ExtentReportManagerListener implements IExecutionListener {

    @Override
    public void onExecutionStart() {
        ExtentReportManager.getReportObject();
    }

    @Override
    public void onExecutionFinish() {
        ExtentReportManager.getReportObject().flush();
    }
}
