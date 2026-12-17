package com.javapractice.framework.utils;

import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class TestDataFactory {

    public static String generateFutureEventDate() {
        ZonedDateTime futureEventDate = ZonedDateTime.now(ZoneOffset.UTC).plusDays(30);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        return futureEventDate.format(formatter);
    }

    public static String generateDynamicTitle() {
        return "Test Event " + System.currentTimeMillis();
    }

    public static String generateUniqueImageUrl() {
        return "https://example.com/images/" + UUID.randomUUID() + ".jpg";
    }

    public static String generateDynamicCustomerName() {
        return "Test User " + System.currentTimeMillis();
    }

    public static String generateDynamicPhoneNumber() {
        return "+1" + (1000000000 + (int)(Math.random() * 900000000));
    }

    public static Map<String, String> buildRegistrationPayload() {
        Map<String, String> payload = new HashMap<>();
        payload.put("email", "testuser_" + System.currentTimeMillis() + "@example.com");
        payload.put("password", "P@ssw0rd");
        return payload;
    }

    public static Map<String, String> buildLoginPayload() {
        Map<String, String> payload = new HashMap<>();
        payload.put("email", "christrimm87@gmail.com");
        payload.put("password", "P@ssw0rd");
        return payload;
    }

    public static Map<String, Object> buildEventPayload() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("title", generateDynamicTitle());
        payload.put("description", "A new music concert event");
        payload.put("category", "Concert");
        payload.put("venue", "Pepsi Center");
        payload.put("city", "Denver");
        payload.put("eventDate", generateFutureEventDate());
        payload.put("price", 50.00);
        payload.put("totalSeats", 200);
        payload.put("availableSeats", 200);
        payload.put("imageUrl", generateUniqueImageUrl());
        return payload;
    }

    public static Map<String, Object> buildBookingPayload() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("eventId", 86116); // Replace with a valid event ID
        payload.put("customerName", generateDynamicCustomerName());
        payload.put("customerEmail", "customer_" + System.currentTimeMillis() + "@example.com");
        payload.put("customerPhone", generateDynamicPhoneNumber());
        payload.put("quantity", "2");
        return payload;
    }
}