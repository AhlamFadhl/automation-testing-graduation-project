package listeners;


import base.BaseTest;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.*;
import utils.Log;

import java.io.File;
import java.io.IOException;

public class TestListener implements ITestListener, IExecutionListener, IInvokedMethodListener {

    @Override
    public void onTestStart(ITestResult result) {
        Log.info("STARTED:"+ result.getTestClass().getName()+"."+result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        Log.info("PASSED: "+result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        Log.error("FAILED: "+result.getName()+" - Reason: "+
                result.getThrowable() != null ? result.getThrowable().getMessage() : "Unknown error");
        WebDriver driver = BaseTest.getDriver();
        if (driver != null) {
            attachScreenshot(driver);
        }
    }

    @Attachment(value = "Failure Screenshot", type = "image/png")
    public byte[] attachScreenshot(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    @Override
    public void onExecutionStart() {
        Log.info("Test Suite Starts Now!");
        cleanAllureResults();

    }

    @Override
    public void onExecutionFinish() {
        Log.info("Test Suite Finished Now");
        generateAllureReport();
    }

    @Override
    public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod()) {

        } else if (method.isConfigurationMethod()) {

        }
    }

    @Override
    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod()) {

        } else if (method.isConfigurationMethod()) {

        }
    }

    private void generateAllureReport() {

        try {
            ProcessBuilder builder = new ProcessBuilder(
                    "cmd.exe",
                    "/c",
                    "allure generate target/allure-results --clean --single-file -o allure-report"
            );

            builder.inheritIO();

            Process process = builder.start();

            int exitCode = process.waitFor();

            if (exitCode == 0) {
                Log.info("Allure report generated successfully!");
                openAllureReport();
            } else {
                Log.error("Allure report generation failed. Exit code: "+ exitCode);
            }

        } catch (IOException | InterruptedException e) {
            Log.error("Error generating Allure report"+e);

            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private void openAllureReport() {
        try {
            ProcessBuilder builder = new ProcessBuilder(
                    "cmd.exe",
                    "/c",
                    "allure open allure-report"
            );

            builder.redirectOutput(ProcessBuilder.Redirect.DISCARD);
            builder.redirectError(ProcessBuilder.Redirect.DISCARD);

            builder.start();

            Log.info("Allure report opened successfully!");

        } catch (IOException e) {
            Log.error("Error opening Allure report"+e);
        }
    }
    private void cleanAllureResults() {

        File resultsDir = new File("target/allure-results");

        if (resultsDir.exists()) {

            File[] files = resultsDir.listFiles(
                    (dir, name) -> name.endsWith(".json")
            );

            if (files != null) {
                for (File file : files) {
                    if (file.delete()) {
                        Log.info("Deleted: "+file.getName());
                    } else {
                        Log.warn("Could not delete: "+file.getName());
                    }
                }
            }
        }
    }
}
