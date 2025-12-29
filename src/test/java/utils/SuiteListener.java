package utils;

import base.BaseTest;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.file.Files;

public class SuiteListener
        implements ITestListener, IAnnotationTransformer {

    @Override
    public void onTestFailure(ITestResult result) {

        try {
            String screenshotDir = System.getProperty("user.dir")
                    + File.separator + "screenshots";

            File dir = new File(screenshotDir);
            if (!dir.exists()) dir.mkdirs();

            String fileName = result.getMethod().getMethodName() + ".png";

            File source = ((TakesScreenshot) BaseTest.getDriver())
                    .getScreenshotAs(OutputType.FILE);

            File destination = new File(
                    screenshotDir + File.separator + fileName
            );

            Files.copy(source.toPath(), destination.toPath());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void transform(ITestAnnotation annotation,
                          Class testClass,
                          Constructor testConstructor,
                          Method testMethod) {

        annotation.setRetryAnalyzer(RetryAnalyzer.class);
    }

    public static class Constants {
        public static final String url =
                "https://www.freecrm.com/";
    }
}
