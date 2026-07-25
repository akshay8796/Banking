package utilities;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retry implements IRetryAnalyzer {

    private int count = 0;
    private final int maxRetry = 1;

    @Override
    public boolean retry(ITestResult result) {

        if (count < maxRetry) {

            count++;

            // Retry count TestNG result mein store karenge
            result.setAttribute("retryCount", count);

            System.out.println(
                    "Retrying Test: "
                    + result.getName()
                    + " | Retry Count: "
                    + count
            );

            return true;
        }

        return false;
    }

    public int getRetryCount() {
        return count;
    }
}