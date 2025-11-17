package com.booker.utility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.CodeLanguage;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;

public class ExtentReporterUtility {
    private static  final Logger logger = LogManager.getLogger(ExtentReporterUtility.class);
    private static ExtentReports extentReports;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public static ExtentReports createExtentReportInstance(String fileName) {
        ExtentSparkReporter extentSparkReporter = new ExtentSparkReporter(fileName);
        extentSparkReporter.config().setDocumentTitle("API Automation Report");
        extentSparkReporter.config().setReportName("Booker API Execution Test Result");
        extentReports = new ExtentReports();
        extentReports.attachReporter(extentSparkReporter);
        extentReports.setSystemInfo("Application", "Restful Booker API");
        extentReports.setSystemInfo("Environment", "QA");
        logger.info("Extent Report initialised");
        return extentReports;
    }

    public static ExtentReports getInstance() {
        if (extentReports == null) {
            createExtentReportInstance("test-output/ExtentReport.html");
        }
        return extentReports;
    }

    public static synchronized  ExtentTest createTest(String testName) {
        ExtentTest extentTest = getInstance().createTest(testName);
        test.set(extentTest);
        return extentTest;
    }

    public static synchronized  ExtentTest getTest() {
        return test.get();
    }

    public static void logInfo(String message) {
        getTest().log(Status.INFO, message);
        logger.info(message);
    }

    public static void logPass(String message) {
        getTest().log(Status.PASS, message);
        logger.info("PASS: {}", message);
    }

    public static void logFail(String message) {
        getTest().log(Status.FAIL, message);
        logger.info("FAIL: {}", message);
    }

    public static void logRequest(String endpoint, String method, Object body, Map<String,String> headers) {
        StringBuilder sb = new StringBuilder();
        sb.append("<b>Endpoint:</b>").append(endpoint).append("<br>");
        sb.append("<b>Method:</b>").append(method).append("<br>");

        if (headers != null) {
            sb.append("<b>Headers:</b><br>");
            headers.forEach((key,value)-> sb.append(key).append(": ").append(value).append("<br>"));
        }
        getTest().info(sb.toString());
        if (body != null) {
            getTest().info(MarkupHelper.createCodeBlock(body.toString(), CodeLanguage.JSON));

        }
        logger.info("Request: {} {}", method, endpoint);
    }

    public static void logResponse(Response response) {
        StringBuilder sb = new StringBuilder();
        sb.append("<b>Status Code:</b>").append(response.getStatusCode()).append("<br>");
        sb.append("<b>Response:</b>").append(response.asPrettyString()).append("<br>");
        getTest().info(sb.toString());
        getTest().info(MarkupHelper.createCodeBlock(response.asPrettyString(), CodeLanguage.JSON));
        logger.info("Response Status : {}", response.getStatusCode());
    }

    public static void flushReport() {
        if (extentReports != null) {
            extentReports.flush();
        }
    }
}
