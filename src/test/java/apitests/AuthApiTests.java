package apitests;

import api.AuthService;
import base.BaseApiTest;
import com.google.gson.Gson;
import com.microsoft.playwright.APIResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import models.ErrorResponse;
import models.LoginRequest;
import models.LoginResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class AuthApiTests extends BaseApiTest {

    private AuthService authService;
    private final Gson gson = new Gson();

    @BeforeEach
    void initService() {
        authService = new AuthService(api);
    }

    // ====================================================================
    //                    LOGIN TESTS (POST /auth/login)
    // ====================================================================

    @Test
    void login_positive_shouldReturnToken() {
        mockApiRoute("*/auth/login", 200, "{\"token\": \"mock_jwt_token\"}");

        LoginRequest request = new LoginRequest("testuser", "password123");
        APIResponse response = authService.login(request);

        assertEquals(200, response.status());
        LoginResponse responseBody = gson.fromJson(response.text(), LoginResponse.class);

        assertNotNull(responseBody.getToken());
        assertEquals("mock_jwt_token", responseBody.getToken());
    }

    @Test
    void login_negative_401_shouldReturnAuthError() {
        mockApiRoute("*/auth/login", 401, "{\"message\": \"Authentication failed\"}");

        LoginRequest request = new LoginRequest("wrong", "wrong");
        APIResponse response = authService.login(request);

        assertEquals(401, response.status());
        ErrorResponse error = gson.fromJson(response.text(), ErrorResponse.class);

        assertEquals("Authentication failed", error.getMessage());
    }
}