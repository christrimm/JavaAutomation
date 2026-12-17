package com.javapractice.tests.api;

import java.util.Map;
import io.restassured.response.Response;

public class RegApi extends BaseApi {
    public Response register(Map<String, String> payload) {
        return sendRequest("POST", "/auth/register", payload, null);
    }
}
