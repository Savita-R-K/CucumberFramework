package utils;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

    private static final int maxRetry=2;
    private  int retryCount =0;
    @Override
    public boolean retry(ITestResult result){
        if(retryCount<maxRetry) {
            retryCount++;
            System.out.println(
                    "Retrying test: " + result.getName()
                            + " | Retry count: " + retryCount
            );
            return true;
        }
        return false;
    }
}
