package com.booker.stepdef;

import com.booker.config.PropertyReader;
import com.booker.model.*;
import com.booker.utility.ApiHelper;
import com.booker.utility.ExtentReporterUtility;
import com.booker.utility.SchemaValidator;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class UpdateBookingSteps {

    private static final Logger logger = LogManager.getLogger(UpdateBookingSteps.class);
    private ApiHelper apiHelper;
    private BookingDetails bookingDetails;
    private BookingDetails updatedBookingDetails;
    private Response response;
    private BookingResponse bookingResponse;
    private int bookingId;
    private BookingSteps bookingSteps;

    public UpdateBookingSteps() throws Exception {
        this.apiHelper = new ApiHelper();
    }

    @Given("the user has an existing booking")
    public void the_user_has_an_existing_booking() {
        logger.info("Creating an initial booking to be updated");
        if (bookingDetails == null) {
            BookingDates bookingDates = new BookingDates("2024-01-01", "2024-01-05");
            bookingDetails = new BookingDetails("Initial", "Guest", 100, true, bookingDates, "Breakfast");
        }
        response = apiHelper.createBooking(bookingDetails);
        SchemaValidator.validateBookingResponseSchema(response);
        bookingResponse = response.as(BookingResponse.class);
        bookingId = bookingResponse.getBookingid();
        Assert.assertTrue(bookingId > 0, "Booking id should be > 0");
    }

    @Given("the user has updated booking details with firstname {string} lastname {string} price {int} depositpaid {string} checkin {string} checkout {string} needs {string}")
    public void the_user_has_updated_booking_details(
            String firstName,
            String lastName,
            Integer price,
            String depositPaidFlag,
            String checkin,
            String checkout,
            String additionalNeeds) {

        logger.info("Creating updated booking details");
        BookingDates bookingDates = new BookingDates(checkin, checkout);
        updatedBookingDetails = new BookingDetails(
                firstName,
                lastName,
                price,
                Boolean.parseBoolean(depositPaidFlag),
                bookingDates,
                additionalNeeds
        );
    }

    @When("the user calls update booking endpoint")
    public void the_user_calls_update_booking_endpoint() {
        response = apiHelper.updateBooking(bookingId, BookingSteps.token, updatedBookingDetails);
    }

    @When("the user calls update booking endpoint without auth token")
    public void the_user_calls_update_booking_endpoint_without_content_type_header() {
        response = apiHelper.updateBookingWithoutToken(bookingId, updatedBookingDetails);
    }

    @Then("the booking should be updated successfully")
    public void the_booking_should_be_updated_successfully() {
        BookingDetails responseBookingDetails = response.as(BookingDetails.class);
        Assert.assertEquals(responseBookingDetails.getFirstname(), updatedBookingDetails.getFirstname());
        Assert.assertEquals(responseBookingDetails.getLastname(), updatedBookingDetails.getLastname());
        Assert.assertEquals(responseBookingDetails.getTotalprice(), updatedBookingDetails.getTotalprice());
        Assert.assertEquals(responseBookingDetails.isDepositpaid(), updatedBookingDetails.isDepositpaid());
        Assert.assertEquals(responseBookingDetails.getBookingdates().getCheckindate(), updatedBookingDetails.getBookingdates().getCheckindate());
        Assert.assertEquals(responseBookingDetails.getBookingdates().getCheckoutdate(), updatedBookingDetails.getBookingdates().getCheckoutdate());
        Assert.assertEquals(responseBookingDetails.getAdditionalneeds(), updatedBookingDetails.getAdditionalneeds());
    }

    @Then("the user should receive status code {int} for update booking api call")
    public void the_user_should_receive_status_code_for_booking_call(Integer expectedStatusCode) {
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode,
                "Expected status code: " + expectedStatusCode + " but was: " + response.getStatusCode());
    }
}