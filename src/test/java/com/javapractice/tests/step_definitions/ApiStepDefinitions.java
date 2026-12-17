package com.javapractice.tests.step_definitions;

import io.cucumber.java.en.*;
import io.restassured.response.Response;
import com.javapractice.framework.utils.TestDataFactory;
import com.javapractice.tests.api.AuthApi;
import com.javapractice.tests.api.EventsApi;
import com.javapractice.tests.api.RegApi;
import com.javapractice.tests.api.UserApi;
import com.javapractice.tests.api.BookingsApi;
import com.javapractice.tests.hooks.TestContext;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertTrue;
import java.util.List;
import java.util.Map;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class ApiStepDefinitions {
    
    private TestContext context;

    public ApiStepDefinitions(TestContext context) {
        this.context = context;
    }

    @Given("the API is running")
    public void the_api_isrunning() {
        context.authApi = new AuthApi();
        context.regApi = new RegApi();
        context.userApi = new UserApi();
        context.eventsApi = new EventsApi();
        context.bookingsApi = new BookingsApi();
    }

    @When("I send a login request with valid credentials") 
    public void i_send_a_login_request() {
        Map<String, String> payload = TestDataFactory.buildLoginPayload();
        context.apiResponse = context.authApi.login(payload);
    }

    @Then("the API should return a status code {int}")
    public void verify_status_code(int expectedStatusCode) {
        int actualStatusCode = context.apiResponse.getStatusCode();
        assertEquals(actualStatusCode, expectedStatusCode);
    }

    @Then("the response should contain an authentication token")
    public void verify_token_exists() {
        String token = context.apiResponse.jsonPath().getString("token");
        assertNotNull(token, "The API did not return an authentication token.");
    }

    @When("I register a new account")
    public void i_register_a_new_account() {
        Map<String, String> payload = TestDataFactory.buildRegistrationPayload();
        context.dynamicEmail = payload.get("email");
        context.apiResponse = context.regApi.register(payload);
    }

    @Then("the response confirms the user was created") 
    public void verify_user_is_created() {
        context.apiResponse.then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/registration-schema.json"));

        String responseEmail = context.apiResponse.jsonPath().getString("user.email");
        assertEquals(responseEmail, context.dynamicEmail, "The response email does not match!");
    }

    @Then("I extract the authentication token")
    public void i_extract_the_authentication_token() {
        context.authToken = context.apiResponse.jsonPath().getString("token");
    }

    @Then("I request the current user profile using the token")
    public void i_request_the_user_profile() {
        context.apiResponse = context.userApi.getCurrentUser(context.authToken);
    }

    @Then("the user profile response should match the schema")
    public void response_matches_schema() {
        context.apiResponse.then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/user_profile-schema.json"));

        String responseEmail = context.apiResponse.jsonPath().getString("user.email");
        assertEquals(responseEmail, "christrimm87@gmail.com", "The response email does not match!");
    }

    @Then("I request a list of events")
    public void i_request_the_events() {
        context.apiResponse = context.eventsApi.getEvents(context.authToken);
    }

    @Then("the events reponse should match the schema")
    public void events_reponse_matches_schema() {
        context.apiResponse.then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/events-schema.json"));

        int eventCount  = context.apiResponse.jsonPath().getList("data").size();
        assertTrue(eventCount > 0, "The API returned an empty list of events.");

        int limit = context.apiResponse.jsonPath().getInt("pagination.limit");
        int total = context.apiResponse.jsonPath().getInt("pagination.total");
        if (total > limit) {
            assertEquals(eventCount, limit, "The number of events returned does not match the page limit.");
        }
    }

    @Then ("I create a new event")
    public void i_create_a_new_event() {
        Map<String, Object> payload = TestDataFactory.buildEventPayload();
        context.dynamicTitle = (String) payload.get("title");
        context.dynamicEventDate = (String) payload.get("eventDate");
        context.apiResponse = context.eventsApi.createEvent(payload, context.authToken);
    }

    @Then ("the events response should match the schema")
    public void created_events_reponse_matches_schema() {
        context.apiResponse.then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/create_event-schema.json"));

        String responseTitle = context.apiResponse.jsonPath().getString("data.title");
        assertEquals(responseTitle, context.dynamicTitle, "The created event title does not match!");
    }

    @Then ("I update the created event {string}")
    public void i_update_the_event(String eventId) {
        Map<String, Object> payload = TestDataFactory.buildEventPayload();
        context.apiResponse = context.eventsApi.updateEvent(eventId, payload, context.authToken);

    }

    @Then ("I extract the ID from the fourth event")
    public void i_extract_the_id_from_the_fourth_event() {
        List<Integer> eventIds = context.apiResponse.jsonPath().getList("data.id");

        if (eventIds.size() < 4) {
            throw new RuntimeException("There are not enough events to get the fourth one. Total events: " + eventIds.size());
        }
        context.eventIdToUpdate = String.valueOf(eventIds.get(3));
        System.out.println("Extracted event ID: " + context.eventIdToUpdate);
    }

    @Then ("I update the fourth event with new details")
    public void i_update_the_fourth_event() {
        Map<String, Object> payload = TestDataFactory.buildEventPayload();
        context.dynamicTitle = (String) payload.get("title");
    
        context.apiResponse = context.eventsApi.updateEvent(context.eventIdToUpdate, payload, context.authToken);
    }

    @Then ("I delete the fourth event")
    public void i_delete_the_fourth_event() {
        String cleanId = context.eventIdToUpdate.trim();
        System.out.println("DELETING EVENT ID: [" + cleanId + "]");
        
        context.apiResponse = context.eventsApi.deleteEvent(cleanId, context.authToken);
        
        assertEquals(context.apiResponse.getStatusCode(), 200, "The delete API did not return 201!");
    }

    @Then ("the event should no longer exist")
    public void the_event_should_no_longer_exist() {

        Response getResponse = context.eventsApi.getEventById(context.eventIdToUpdate, context.authToken);
        int statusCode = getResponse.getStatusCode();

        assertEquals(statusCode, 404, "The event still exists after 5 seconds!");
    
        boolean isSuccess = getResponse.jsonPath().getBoolean("success");
        assertFalse(isSuccess, "The 'success' flag should be false for a 404!");
    
        String errorMsg = getResponse.jsonPath().getString("error");
        assertTrue(errorMsg.contains("not found"), "The error message did not indicate a missing event!");
    }

    @And("I extract the ID from the created event")
    public void i_extract_the_id_from_the_created_event() {
        int newEventId = context.apiResponse.jsonPath().getInt("data.id");
        context.eventIdToUpdate = String.valueOf(newEventId);
    }

    @Then("I request a list of bookings")
    public void I_request_a_list_of_bookings() {
        context.apiResponse = context.bookingsApi.listBookings(context.authToken);
    }

    @Then("the bookings response should match the schema")
    public void the_bookings_response_should_match_the_schema() {
        context.apiResponse.then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/bookings-schema.json"));

        int bookingCount  = context.apiResponse.jsonPath().getList("data").size();
        assertTrue(bookingCount > 0, "The API returned an empty list of bookings.");
    }

    @Then("I create a new booking")
    public void I_create_a_new_booking() {
        Map<String, Object> payload = TestDataFactory.buildBookingPayload();
        context.dynamicCustomerName = (String) payload.get("customerName");
        context.dynamicEmail = (String) payload.get("customerEmail");
        context.dynamicPhoneNumber = (String) payload.get("customerPhone");
        context.apiResponse = context.bookingsApi.createBooking(payload, context.authToken);    
    }

    @Then ("the booking response should match the schema")
    public void the_booking_response_should_match_the_schema() {
        context.apiResponse.then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/create_booking-schema.json"));

        String responseCustomerName = context.apiResponse.jsonPath().getString("data.customerName");
        String responseCustomerEmail = context.apiResponse.jsonPath().getString("data.customerEmail");
        String responseCustomerPhone = context.apiResponse.jsonPath().getString("data.customerPhone");
        assertEquals(responseCustomerName, context.dynamicCustomerName, "The created booking customer name does not match!");
        assertEquals(responseCustomerEmail, context.dynamicEmail, "The created booking customer email does not match!");
        assertEquals(responseCustomerPhone, context.dynamicPhoneNumber, "The created booking customer phone does not match!");
    }
}
