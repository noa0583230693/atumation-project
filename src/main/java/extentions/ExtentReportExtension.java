package extentions;

import com.aventstack.extentreports.ExtentTest;
import org.junit.jupiter.api.extension.AfterAllCallback;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.BeforeTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import report.ExtentReportManager;
import report.ExtentTestManager;

public class ExtentReportExtension implements BeforeTestExecutionCallback, AfterTestExecutionCallback, AfterAllCallback {
    private static ExtentTest extentTest;
    private String testName;
    @Override
    public void beforeTestExecution(ExtensionContext context) throws Exception {
        testName = context.getDisplayName().replaceAll("[^a-zA-Z0-9]", "_");
        extentTest = ExtentReportManager.getExtent().createTest(testName);
        ExtentTestManager.setTest(extentTest);
    }
    @Override
    public void afterAll(ExtensionContext context) throws Exception {
        ExtentReportManager.flushReport();
    }

    @Override
    public void afterTestExecution(ExtensionContext context) throws Exception {
        if (context.getExecutionException().isPresent()) {
            extentTest.fail(context.getExecutionException().get().getMessage());
        }

    }
}
