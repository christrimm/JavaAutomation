package com.javapractice.tests.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.http.ContentType;

public class BaseApi {
    protected final String baseUrl = "https://api.eventhub.rahulshettyacademy.com/api";

    protected Response sendRequest(String method, String endpoint, Object payload, String token) {
        var request = RestAssured.given()
            .baseUri(baseUrl)
            .header("Accept", "application/json");

        if (payload != null) {
            request.contentType(ContentType.JSON)
            .body(payload);
        }
        if (token != null && !token.isEmpty()) {
            request.header("Authorization", "Bearer " + token);
        }

        switch (method.toUpperCase()) {
            case "POST":
                return request.when().post(endpoint).then().extract().response();
            case "GET":
                return request.when().get(endpoint).then().extract().response();
            case "PUT":
                return request.when().put(endpoint).then().extract().response();
            case "DELETE":
                return request.when().delete(endpoint).then().log().all().extract().response();
            default:
                throw new IllegalArgumentException("Unsupported HTTP method: " + method);
        }
    }
}
