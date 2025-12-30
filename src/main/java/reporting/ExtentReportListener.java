package reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.*;
import org.testng.xml.XmlSuite;

import java.util.List;
import java.util.Map;

public class ExtentReportListener implements IReporter {

    private ExtentReports extent;

    @Override
    public void generateReport(List<XmlSuite> xmlSuites,
                               List<ISuite> suites,
                               String outputDirectory) {
        outputDirectory ="C://Users//gaurav//CucumberEclipsefolder//RestAssured Practice//Reports//";

        extent = new ExtentReports();
        ExtentSparkReporter spark =
                new ExtentSparkReporter(outputDirectory + "ExtentReport.html");

        extent.attachReporter(spark);

        for (ISuite suite : suites) {
            Map<String, ISuiteResult> suiteResults = suite.getResults();
            for (ISuiteResult result : suiteResults.values()) {
                ITestContext context = result.getTestContext();
                buildTestNodes(context.getPassedTests(),"PASS");
                buildTestNodes(context.getFailedTests(),"FAIL");
                buildTestNodes(context.getSkippedTests(),"SKIP");
            }
        }
        extent.flush();
    }

    private void buildTestNodes(IResultMap tests, String status){
        if(tests.size() > 0){
            for(ITestResult result : tests.getAllResults()){
                ExtentTest test = extent.createTest(result.getMethod().getMethodName());
              //  ExtentTestManager.setTest(test);
            }
        }
    }

}
