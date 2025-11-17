package com.booker.stepdef;

import com.booker.config.PropertyReader;
import com.booker.model.AuthenticationRequest;
import com.booker.model.AuthenticationResponse;
import com.booker.model.BookingDetails;
import com.booker.utility.ApiHelper;
import com.booker.utility.ExtentReporterUtility;
import com.booker.utility.SchemaValidator;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

import java.io.IOException;

public class AuthSteps {
    private static Logger logger = LogManager.getLogger(AuthSteps.class);
    private Response response;
    private AuthenticationRequest authenticationRequest;
    private ApiHelper apiHelper;
    private BookingDetails bookingDetails;

    public AuthSteps() throws IOException {
        apiHelper = new ApiHelper();
    }

    @Given("the user has valid credentials")
    public void the_user_has_valid_credentials() throws IOException {
    logger.info("Setting up authentication credentials");
        ExtentReporterUtility.logInfo("Preparing authentication credentials");
        authenticationRequest = new AuthenticationRequest(new PropertyReader().getPropertyValue("auth.username"),
                new PropertyReader().getPropertyValue("auth.password"));
        logger.debug("Username: {}", authenticationRequest.getUsername());
    }

    @Given("the user has credentials with incorrect user name")
    public void the_user_has_credentials_with_incorrect_user_name() throws IOException {
        logger.info("Setting up authentication credentials");
        ExtentReporterUtility.logInfo("Preparing authentication credentials");
        authenticationRequest = new AuthenticationRequest("amit",
                new PropertyReader().getPropertyValue("auth.password"));
        logger.debug("Username: {}", authenticationRequest.getUsername());
    }

    @Given("the user has credentials with incorrect password")
    public void the_user_has_credentials_with_incorrect_password() throws IOException {
        logger.info("Setting up authentication credentials");
        ExtentReporterUtility.logInfo("Preparing authentication credentials");
        authenticationRequest = new AuthenticationRequest(new PropertyReader().getPropertyValue("auth.username"),
                "pass");
    }
    @When("the user calls create auth endpoint")
    public void the_user_calls_create_auth_endpoint() {
    logger.info("Calling POST request to /auth");
    ExtentReporterUtility.logInfo("Calling authentication endpoint");
    response = apiHelper.createToken(authenticationRequest);
    logger.info("Response status: {}", response.getStatusCode());
    }

    @Then("^the user should receive status code (\\d+) for (\\/auth) call$")
    public void the_user_should_receive_status_code(Integer expectedStatusCode, String endpoint) {
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode,"Expected status code: {}" + expectedStatusCode + " but was: " + response.getStatusCode());
    }

    @And("the user should receive a valid token")
    public void the_user_should_receive_a_valid_token() {
        AuthenticationResponse authenticationResponse = response.as(AuthenticationResponse.class);
        Assert.assertNotNull(authenticationResponse.getToken(),"Token is null");
        SchemaValidator.validateAuthSuccessSchema(response);
    }

    @And("the user should not receive a valid token")
    public void the_user_should_not_receive_a_valid_token() {
        AuthenticationResponse authenticationResponse = response.as(AuthenticationResponse.class);
        Assert.assertEquals(authenticationResponse.getReason(), "Bad credentials","Token is not null");
    }
}
