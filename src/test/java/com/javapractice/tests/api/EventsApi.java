package com.javapractice.tests.api;

import java.util.Map;
import io.restassured.response.Response;

public class EventsApi extends BaseApi {
    public Response updateEvent(String eventId, Map<String, Object> payload, String token) {
        return sendRequest("PUT", "/events/" + eventId, payload, token);
    }

    public Response getEvents(String token) {
        return sendRequest("GET", "/events", null, token);
    }

    public Response getEventById(String eventId, String token) {
        return sendRequest("GET", "/events/" + eventId, null, token);
    }

    public Response createEvent(Map<String, Object> payload, String token) {
        return sendRequest("POST", "/events", payload, token);
    }

    public Response deleteEvent(String eventId, String token) {
        return sendRequest("DELETE", "/events/" + eventId, null, token);
    }
}
