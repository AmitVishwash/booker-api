package com.booker.utility;

import com.booker.model.AuthenticationRequest;
import com.booker.model.BookingDetails;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class ApiHelper {
    Map<String, String> headers = null;
    private static Logger logger = LogManager.getLogger(ApiHelper.class);
    private RequestSpecification requestSpecification;
    public Response response;

    public ApiHelper() throws IOException {
        this.requestSpecification = RequestLogging.getRequestSpec();
        headers = new HashMap<>();
    }

    public Response createToken(AuthenticationRequest authenticationRequest) {
        logger.info("Creating authentication token");
        setHeader();
        ExtentReporterUtility.logRequest("/auth", "POST", authenticationRequest, headers);
        response = given()
                .spec(requestSpecification)
                .headers(headers)
                .body(authenticationRequest)
                .when()
                .post("/auth");
        ExtentReporterUtility.logResponse(response);
        return response;
    }

    public Response createBooking(BookingDetails bookingdetails) {
        logger.info("Creating new booking");
        setHeader();
        ExtentReporterUtility.logRequest("/booking", "POST",bookingdetails, headers);
        response = given()
                .spec(requestSpecification)
                .headers(headers)
                .body(bookingdetails)
                .when()
                .post("/booking");
        ExtentReporterUtility.logResponse(response);
        return  response;
    }


    public Response createBookingWithoutHeader(BookingDetails bookingdetails) {
        logger.info("Creating new booking without Content-Type header");
        setHeader();
        headers.remove("Content-Type");
        ExtentReporterUtility.logRequest("/booking", "POST", bookingdetails, headers);
        response = given()
                .spec(requestSpecification)
                .headers(headers)
                .body(bookingdetails)
                .when()
                .post("/booking");
        ExtentReporterUtility.logResponse(response);
        return response;
    }

    public Response createBookingWithIncorrectPropertyCase(Map<String, Object> requestBody) {
        logger.info("Creating new booking with incorrectly cased property names");
        setHeader();
        ExtentReporterUtility.logRequest("/booking", "POST", requestBody, headers);
        response = given()
                .spec(requestSpecification)
                .headers(headers)
                .body(requestBody)
                .when()
                .post("/booking");
        ExtentReporterUtility.logResponse(response);
        return response;
    }

    public Response updateBooking(int bookingId, String token, BookingDetails bookingDetails) {
        logger.info("Updating booking with id {}", bookingId);
        setHeader();
        headers.put("Cookie", "token=" + token);
        ExtentReporterUtility.logRequest("/booking/" + bookingId, "PUT", bookingDetails, headers);
        response = given()
                .spec(requestSpecification)
                .headers(headers)
                .body(bookingDetails)
                .when()
                .put("/booking/" + bookingId);
        ExtentReporterUtility.logResponse(response);
        return response;
    }

    public Response updateBookingWithoutToken(int bookingId,BookingDetails bookingDetails) {
        logger.info("Updating booking with id {} without auth token", bookingId);
        setHeader();
        ExtentReporterUtility.logRequest("/booking/" + bookingId, "PUT", bookingDetails, headers);
        response = given()
                .spec(requestSpecification)
                .headers(headers)
                .body(bookingDetails)
                .when()
                .put("/booking/" + bookingId);
        ExtentReporterUtility.logResponse(response);
        return response;
    }

    public Map<String, String> setHeader(){
        headers.put("Content-Type", "application/json");
        headers.put("Accept", "application/json");
        return headers;
    }
}
