package com.javapractice.tests.api;

import java.util.Map;
import io.restassured.response.Response;

public class AuthApi extends BaseApi {
    public Response login(Map<String, String> payload) {
        return sendRequest("POST", "/auth/login", payload, null);
    }
}
