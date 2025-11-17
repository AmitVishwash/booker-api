package com.booker.stepdef;

import com.booker.config.PropertyReader;
import com.booker.model.*;
import com.booker.utility.ApiHelper;
import com.booker.utility.ExtentReporterUtility;
import com.booker.utility.SchemaValidator;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

import java.util.HashMap;
import java.util.Map;

public class BookingSteps {
    private static final Logger logger = LogManager.getLogger(BookingSteps.class);
    private ApiHelper apiHelper;
    private BookingResponse bookingResponse;
    private BookingDetails bookingDetails;
    private Response response;
    AuthenticationResponse authenticationResponse;
    public static String token;

    public BookingSteps() throws Exception {
        apiHelper = new ApiHelper();
    }
    @Given("the user has valid authentication token")
    public void the_user_has_valid_authentication_token() throws Exception {
        response = apiHelper.createToken(new AuthenticationRequest(new PropertyReader().getPropertyValue("auth.username"),
                new PropertyReader().getPropertyValue("auth.password")));
         authenticationResponse = response.as(AuthenticationResponse.class);
        Assert.assertNotNull(authenticationResponse.getToken(),"Token is null");
        retrieveAuthenticationToken();
        ExtentReporterUtility.logResponse(response);
    }


    @Given("the user have booking details with firstname {string} lastname {string} price {int} depositpaid {string} checkin {string} checkout {string} needs {string}")
    public void the_user_have_booking_details_with_firstname_lastname_price_deposit_true_checkin_checkout_needs(String firstName, String lastName, Integer price, String depositPaidFlag, String checkin, String checkout, String additionalNeeds) {
       logger.info("Creating booking details");
        BookingDates bookingDates = new BookingDates(checkin,checkout);
        bookingDetails = new BookingDetails(firstName,lastName,price,Boolean.parseBoolean(depositPaidFlag),bookingDates,additionalNeeds);

    }
    @When("the user calls create booking endpoint")
    public void the_user_calls_create_booking_endpoint() {
        response = apiHelper.createBooking(bookingDetails);
    }

    @When("the user calls create booking endpoint with incorrect property casing")
    public void the_user_calls_create_booking_endpoint_with_incorrect_property_casing() {
        Map<String, Object> invalidBody = new HashMap<>();
        invalidBody.put("FirstName", bookingDetails.getFirstname());
        invalidBody.put("LastName", bookingDetails.getLastname());
        invalidBody.put("TotalPrice", bookingDetails.getTotalprice());
        invalidBody.put("DepositPaid", bookingDetails.isDepositpaid());

        Map<String, String> invalidBookingDates = new HashMap<>();
        invalidBookingDates.put("CheckIn", bookingDetails.getBookingdates().getCheckindate());
        invalidBookingDates.put("CheckOut", bookingDetails.getBookingdates().getCheckoutdate());
        invalidBody.put("BookingDates", invalidBookingDates);

        invalidBody.put("AdditionalNeeds", bookingDetails.getAdditionalneeds());

        response = apiHelper.createBookingWithIncorrectPropertyCase(invalidBody);
    }

    @When("the user calls create booking endpoint without content type header")
    public void the_user_calls_create_booking_endpoint_without_content_type_header() {
        response = apiHelper.createBookingWithoutHeader(bookingDetails);
    }

    @Then("the booking should be created successfully")
    public void the_booking_should_be_created_successfully() {
        bookingResponse = response.as(BookingResponse.class);
        BookingDetails responseBookingDetails =  bookingResponse.getBooking();
        Assert.assertEquals(responseBookingDetails.getFirstname(),bookingDetails.getFirstname());
        Assert.assertEquals(responseBookingDetails.getLastname(),bookingDetails.getLastname());
        Assert.assertEquals(responseBookingDetails.getBookingdates().getCheckindate(),bookingDetails.getBookingdates().getCheckindate());
        Assert.assertEquals(responseBookingDetails.getBookingdates().getCheckoutdate(),bookingDetails.getBookingdates().getCheckoutdate());
        Assert.assertEquals(responseBookingDetails.getAdditionalneeds(),bookingDetails.getAdditionalneeds());
        SchemaValidator.validateBookingResponseSchema(response);
    }
    @Then("the response should contain booking id")
    public void the_response_should_contain_booking_id() {
       Assert.assertTrue(bookingResponse.getBookingid() > 0,"Booking id is null");
    }

    @Then("^the user should receive status code (\\d+) for (\\/booking) call$")
    public void the_user_should_receive_status_code_for_booking_call(Integer expectedStatusCode, String endpoint) {
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode,"Expected status code: {}" + expectedStatusCode + " but was: " + response.getStatusCode());
    }


    public String retrieveAuthenticationToken() {
        token = authenticationResponse.getToken();
        return token;
    }

}
