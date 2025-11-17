package com.booker.stepdef;

import com.booker.utility.ExtentReporterUtility;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Hooks {
    private static Logger logger = LogManager.getLogger(Hooks.class);

    @Before
    public void setup(Scenario scenario) {
        logger.info("********************** Starting Scenario: {} **********************", scenario.getName());
        ExtentReporterUtility.createTest(scenario.getName());
        ExtentReporterUtility.logInfo("Scenario started: {}" + scenario.getName());
    }

    @After
    public void cleanup(Scenario scenario) {
        if (scenario.isFailed()) {
            logger.error("Scenario Failed: {}", scenario.getName());
            ExtentReporterUtility.logFail("Scenario Failed");
        }
        else {
            logger.error("Scenario Passed: {}", scenario.getName());
            ExtentReporterUtility.logPass("Scenario Passed");
        }

        logger.info("********************** Scenario Execution Ended **********************\n");
        ExtentReporterUtility.flushReport();
    }
}
