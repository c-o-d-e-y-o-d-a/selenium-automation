package base;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.*;
import utils.SuiteListener;

import java.io.File;
import java.lang.reflect.Method;
import java.time.Duration;

@Listeners(SuiteListener.class)
public class BaseTest {

    protected static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    protected static ThreadLocal<WebDriverWait> wait = new ThreadLocal<>();

    protected ExtentReports extent;
    protected ExtentTest logger;

    @BeforeTest
    public void setupReport() {
        String path = System.getProperty("user.dir") + "/reports/AutomationReport.html";
        ExtentSparkReporter reporter = new ExtentSparkReporter(path);
        reporter.config().setTheme(Theme.DARK);
        reporter.config().setReportName("Login Automation Report");

        extent = new ExtentReports();
        extent.attachReporter(reporter);
    }

    @BeforeMethod
    @Parameters("browser")
    public void setup(String browser, Method method) {
        logger = extent.createTest(method.getName());
        setupDriver(browser);
        getDriver().manage().window().maximize();
        getDriver().get(SuiteListener.Constants.url);
        wait.set(new WebDriverWait(getDriver(), Duration.ofSeconds(15)));
    }

    public void setupDriver(String browser) {
        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver.set(new ChromeDriver());
        } else if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver.set(new FirefoxDriver());
        } else if (browser.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            driver.set(new EdgeDriver());
        } else {
            throw new RuntimeException("Invalid browser");
        }
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static WebDriverWait getWait() {
        return wait.get();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.SUCCESS)
            logger.pass("Test Passed");
        else
            logger.fail(result.getThrowable());

        getDriver().quit();
        driver.remove();
    }

    @AfterTest
    public void flushReport() {
        extent.flush();
    }
}
