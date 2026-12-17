package com.javapractice.tests.api;

import io.restassured.response.Response;

public class UserApi extends BaseApi {

    public Response getCurrentUser(String token) {
        return sendRequest("GET", "/auth/me", null, token);
    }
}
