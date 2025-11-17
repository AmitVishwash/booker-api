package com.booker.utility;

import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;

public class SchemaValidator {

    private static final Logger logger = LogManager.getLogger(SchemaValidator.class);
    private static final String SCHEMA_BASE_PATH = "src/test/resources/schemas/";
    private static final String JSON_SCHEMA_EXTENSION = ".json";

    public static boolean validateJsonSchema(Response response, String schemaFileName) {
        boolean isValid = false;
        try {
            File schemaFile = new File(SCHEMA_BASE_PATH + schemaFileName + JSON_SCHEMA_EXTENSION);
            response.then().assertThat().body(JsonSchemaValidator.matchesJsonSchema(schemaFile));
            ExtentReporterUtility.logPass("Schema validation passed for: {} " + schemaFileName);
            isValid = true;
        } catch (AssertionError e) {
            logger.error("Schema validation failed for schema: " + schemaFileName, e);
            ExtentReporterUtility.logFail("Schema validation failed for schema: " + e.getMessage());
            throw e;
        }
        return isValid;
    }

    public static void validateAuthSuccessSchema(Response response) {
        validateJsonSchema(response, "auth-success-schema");
    }

    public static void validateAuthErrorSchema(Response response) {
        validateJsonSchema(response, "auth-error-schema");
    }

    public static void validateBookingResponseSchema(Response response) {
        validateJsonSchema(response, "booking-response-schema");
    }
}
