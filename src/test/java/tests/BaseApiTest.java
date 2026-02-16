package tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.restassured.RestAssured;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class BaseApiTest {
    protected static ExtentReports extent;
    protected static ExtentTest test;

    @BeforeSuite
    public void reportSetup() {
        ExtentSparkReporter spark = new ExtentSparkReporter("reports/ApiTestReport.html");
        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Environment", "QA - Petstore");
        extent.setSystemInfo("Tester", "Mert Murat Kirmizi");

        RestAssured.baseURI = "https://petstore.swagger.io/v2";
    }

    @AfterSuite
    public void reportTeardown() {
        extent.flush();
    }
}
