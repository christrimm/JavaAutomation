package com.javapractice.tests.api;

import java.util.Map;
import io.restassured.response.Response;

public class BookingsApi extends BaseApi {
    // This class can be used for future API methods related to listing bookings
    public Response listBookings(String token) {
        return sendRequest("GET", "/bookings", null, token);
    }

    public Response createBooking(Map<String, Object> payload, String token) {
        return sendRequest("POST", "/bookings", payload, token);
    }
}
