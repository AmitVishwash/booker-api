package com.booker.utility;

import com.booker.config.PropertyReader;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;

public class RequestLogging {
    private static Logger logger = LogManager.getLogger(RequestLogging.class);

    public static RequestSpecification getRequestSpec() throws IOException {
        PropertyReader propertyReader = new PropertyReader();
        RestAssured.baseURI = propertyReader.getPropertyValue("base.uri");
        return new RequestSpecBuilder()
                .addFilter(new RequestLoggingFilter())
                .addFilter(new ResponseLoggingFilter())
                .build();


    }
}
