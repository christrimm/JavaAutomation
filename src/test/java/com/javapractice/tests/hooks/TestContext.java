package com.javapractice.tests.hooks;

import org.openqa.selenium.WebDriver;
import com.javapractice.framework.pages.LoginPage;
import com.javapractice.tests.api.AuthApi;
import com.javapractice.tests.api.BookingsApi;
import com.javapractice.tests.api.EventsApi;
import com.javapractice.tests.api.RegApi;
import com.javapractice.tests.api.UserApi;
import io.restassured.response.Response;

public class TestContext {
    public WebDriver driver;
    public LoginPage loginPage;

        // API Context
    public AuthApi authApi;
    public RegApi regApi;
    public UserApi userApi;
    public EventsApi eventsApi;
    public Response apiResponse;
    public BookingsApi bookingsApi;
    public String dynamicEmail;
    public String authToken;
    public String dynamicTitle;
    public String dynamicEventDate;
    public String dynamicCustomerName;
    public String dynamicPhoneNumber;
    public String eventIdToUpdate;
    public String eventIdToDelete;
}