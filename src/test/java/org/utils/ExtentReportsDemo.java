package org.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportsDemo {

    static ExtentReports extent;

    public static ExtentReports getExtentReporter(){
        String path = System.getProperty("user.dir") + "/reports/index.html";
        ExtentSparkReporter reporter = new ExtentSparkReporter(path);
        reporter.config().setDocumentTitle("Appium Test Report");
        reporter.config().setReportName("Extent Report");

        extent  = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("Tester", "GJ");
        return extent;
    }
}
