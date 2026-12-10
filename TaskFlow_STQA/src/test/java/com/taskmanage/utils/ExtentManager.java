
package com.taskmanage.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {

            ExtentSparkReporter reporter =
                new ExtentSparkReporter("reports/TaskFlowReport.html");

            extent = new ExtentReports();
            extent.attachReporter(reporter);

            extent.setSystemInfo("Project", "TaskFlow");
            extent.setSystemInfo("Testing Tool", "Selenium");
            extent.setSystemInfo("Framework", "TestNG");
            extent.setSystemInfo("Design Pattern", "POM");
        }

        return extent;
    }
}
