package apiTests.tests;

import Base.AllureReportListener;
import apiTests.apiBase.ApiBaseReqRes;
import apiTests.apiData.ApiConfig;
import apiTests.apiData.reqres.*;
import io.qameta.allure.*;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.util.List;

/**
 * Advanced ReqRes API Test Suite with Pojo Objects
 * Demonstrates using strongly-typed request/response objects
 * 
 * Test Coverage:
 * - Login authentication tests
 * - User CRUD operations using Pojo objects
 * - Pojo deserialization and assertions
 * - Error handling scenarios
 * 
 * @author QA Team
 * @version 1.0
 */
@Slf4j
@Epic("ReqRes API Automation")
@Feature("Advanced Tests with Pojo Objects")
@Listeners(AllureReportListener.class)
public class ReqResAdvancedTests extends ApiBaseReqRes {

    // ============= LOGIN TESTS =============

    /**
     * Test: Login with valid credentials
     * Expected: 200 OK with auth token
     */
    @Test(description = "Login with valid credentials")
    @Story("Authentication")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify successful login returns valid authentication token")
    public void testLoginSuccessful() {
        log.info("Starting test: Login with valid credentials");
        
        LoginRequest loginRequest = LoginRequest.createValidLogin();
        log.info("Attempting login with email: {}", loginRequest.getEmail());
        
        Response response = executePost(ApiConfig.LOGIN, loginRequest);
        
        verifyStatusCode(response, 200);
        
        LoginResponse loginResponse = deserializeAsLoginResponse(response);
        
        assert loginResponse.isSuccessful() : "Login should be successful";
        assert loginResponse.getAuthToken() != null : "Auth token should not be null";
        assert !loginResponse.getAuthToken().isEmpty() : "Auth token should not be empty";
        
        log.info("Login successful. Token: {}", loginResponse.getAuthToken());
    }

    /**
     * Test: Login with missing email
     * Expected: 400 Bad Request with error message
     */
    @Test(description = "Login with missing email - negative test")
    @Story("Authentication")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify login fails gracefully with missing email")
    public void testLoginMissingEmail() {
        log.info("Starting test: Login with missing email");
        
        LoginRequest loginRequest = LoginRequest.createInvalidLoginMissingEmail();
        
        Response response = executePost(ApiConfig.LOGIN, loginRequest);
        
        verifyStatusCode(response, 400);
        
        LoginResponse loginResponse = deserializeAsLoginResponse(response);
        
        assert loginResponse.hasFailed() : "Login should fail";
        assert loginResponse.getErrorMessage() != null : "Error message should be present";
        assert loginResponse.getErrorMessage().contains("email") : "Error message should mention email";
        
        log.info("Login correctly failed with error: {}", loginResponse.getErrorMessage());
    }

    /**
     * Test: Login with missing password
     * Expected: 400 Bad Request with error message
     */
    @Test(description = "Login with missing password - negative test")
    @Story("Authentication")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify login fails gracefully with missing password")
    public void testLoginMissingPassword() {
        log.info("Starting test: Login with missing password");
        
        LoginRequest loginRequest = LoginRequest.createInvalidLoginMissingPassword();
        
        Response response = executePost(ApiConfig.LOGIN, loginRequest);
        
        verifyStatusCode(response, 400);
        
        LoginResponse loginResponse = deserializeAsLoginResponse(response);
        
        assert loginResponse.hasFailed() : "Login should fail";
        assert loginResponse.getErrorMessage() != null : "Error message should be present";
        assert loginResponse.getErrorMessage().contains("password") : "Error message should mention password";
        
        log.info("Login correctly failed with error: {}", loginResponse.getErrorMessage());
    }

    // ============= POJO DESERIALIZATION TESTS =============

    /**
     * Test: Get user and deserialize to Pojo
     * Expected: UserResponse Pojo with all fields populated
     */
    @Test(description = "Get user and deserialize to Pojo")
    @Story("Retrieve Users")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify user data correctly deserialized into UserResponse Pojo")
    public void testGetUserAsObject() {
        log.info("Starting test: Get user and deserialize to Pojo");
        
        int userId = 1;
        Response response = executeGet(ApiConfig.Req_USERS + "/" + userId);
        
        verifyStatusCode(response, 200);
        
        // Deserialize to Pojo
        UserResponse userResponse = deserializeAsUserResponse(response);
        
        assert userResponse.isValid() : "User should be valid (have id and email)";
        assert userResponse.getId() == userId : "User ID should match request";
        assert userResponse.getEmail() != null : "Email should not be null";
        assert userResponse.getFirstName() != null : "First name should not be null";
        assert userResponse.getLastName() != null : "Last name should not be null";
        assert userResponse.getAvatar() != null : "Avatar URL should not be null";
        
        log.info("User retrieved and deserialized: {}", userResponse.getFullName());
        log.info("Email: {}, Avatar: {}", userResponse.getEmail(), userResponse.getAvatar());
    }

    /**
     * Test: Get all users and deserialize to Pojo list
     * Expected: UserListResponse with populated data list
     */
    @Test(description = "Get all users and deserialize to Pojo")
    @Story("Retrieve Users")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify paginated user list correctly deserialized into UserListResponse")
    public void testGetAllUsersAsObject() {
        log.info("Starting test: Get all users and deserialize to Pojo");
        
        Response response = executeGet(ApiConfig.Req_USERS);
        
        verifyStatusCode(response, 200);
        
        // Deserialize to Pojo
        UserListResponse userListResponse = deserializeAsUserListResponse(response);
        
        assert userListResponse.isFirstPage() : "Should be on first page";
        assert userListResponse.getPerPage() > 0 : "Per page should be positive";
        assert userListResponse.getTotal() > 0 : "Total should be positive";
        assert userListResponse.getData() != null : "Data list should not be null";
        assert !userListResponse.getData().isEmpty() : "Data list should not be empty";
        
        int userCount = userListResponse.getUserCountInPage();
        log.info("Retrieved {} users on page {}", userCount, userListResponse.getPage());
        log.info("Total users available: {}, Total pages: {}", userListResponse.getTotal(), userListResponse.getTotalPages());
    }

    /**
     * Test: Get users and search by ID using Pojo utilities
     * Expected: User found in list
     */
    @Test(description = "Get users and search by ID using Pojo")
    @Story("Retrieve Users")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify Pojo utility method findUserById works correctly")
    public void testFindUserByIdInList() {
        log.info("Starting test: Find user by ID in list");
        
        Response response = executeGet(ApiConfig.Req_USERS);
        verifyStatusCode(response, 200);
        
        UserListResponse userListResponse = deserializeAsUserListResponse(response);
        
        int searchUserId = 2;
        UserResponse foundUser = userListResponse.findUserById(searchUserId);
        
        assert foundUser != null : String.format("User with ID %d should be found in list", searchUserId);
        assert foundUser.getId() == searchUserId : "Found user ID should match search criteria";
        
        log.info("Found user: {} ({})", foundUser.getFullName(), foundUser.getEmail());
    }

    /**
     * Test: Get users and search by email using Pojo utilities
     * Expected: Users with matching email domain found
     */
    @Test(description = "Get users and search by email using Pojo")
    @Story("Retrieve Users")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify Pojo utility method findUsersByEmail works correctly")
    public void testFindUsersByEmailInList() {
        log.info("Starting test: Find users by email in list");
        
        Response response = executeGet(ApiConfig.Req_USERS);
        verifyStatusCode(response, 200);
        
        UserListResponse userListResponse = deserializeAsUserListResponse(response);
        
        String emailDomain = "reqres.in";
        List<UserResponse> foundUsers = userListResponse.findUsersByEmail(emailDomain);
        
        assert !foundUsers.isEmpty() : String.format("Users with email containing '%s' should be found", emailDomain);
        
        log.info("Found {} users with email domain: {}", foundUsers.size(), emailDomain);
        foundUsers.forEach(user -> log.info("  - {}: {}", user.getId(), user.getEmail()));
    }

    // ============= CREATE USER WITH POJO TESTS =============

    /**
     * Test: Create user using Pojo and deserialize response
     * Expected: 201 Created with UserResponse containing id and timestamps
     */
    @Test(description = "Create user using Pojo object")
    @Story("Create Users")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify user creation with Pojo request object")
    public void testCreateUserWithPojo() {
        log.info("Starting test: Create user with Pojo");
        
        UserRequest userRequest = UserRequest.createUser("Morpheus", "Leader");
        
        Response response = executePost(ApiConfig.Req_USERS, userRequest);
        
        verifyStatusCode(response, 201);
        
        UserResponse createdUser = deserializeAsUserResponse(response);
        
        assert createdUser.getId() != null : "Created user should have ID";
        assert createdUser.getName().equals(userRequest.getName()) : "Name should match request";
        assert createdUser.getJob().equals(userRequest.getJob()) : "Job should match request";
        assert createdUser.getCreatedAt() != null : "CreatedAt timestamp should be present";
        
        log.info("User created successfully. ID: {}, CreatedAt: {}", 
                 createdUser.getId(), createdUser.getCreatedAt());
    }

    /**
     * Test: Create user with builder pattern
     * Expected: 201 Created with response
     */
    @Test(description = "Create user using builder pattern")
    @Story("Create Users")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify user creation using Pojo builder pattern")
    public void testCreateUserWithBuilder() {
        log.info("Starting test: Create user with builder");
        
        UserRequest userRequest = UserRequest.builder()
                .name("Agent Smith")
                .job("Infiltrator")
                .build();
        
        Response response = executePost(ApiConfig.Req_USERS, userRequest);
        
        verifyStatusCode(response, 201);
        
        UserResponse createdUser = deserializeAsUserResponse(response);
        
        assert createdUser.getName().equals("Agent Smith") : "Name should be 'Agent Smith'";
        assert createdUser.getJob().equals("Infiltrator") : "Job should be 'Infiltrator'";
        
        log.info("User created via builder: {}", createdUser.getName());
    }

    // ============= UPDATE USER WITH POJO TESTS =============

    /**
     * Test: Update user using Pojo and deserialize response
     * Expected: 200 OK with updated UserResponse
     */
    @Test(description = "Update user using Pojo object")
    @Story("Update Users")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify user update with Pojo request object")
    public void testUpdateUserWithPojo() {
        log.info("Starting test: Update user with Pojo");
        
        int userId = 2;
        UserRequest updateRequest = UserRequest.createUser("Neo", "The One");
        
        Response response = executePut(ApiConfig.Req_USERS + "/" + userId, updateRequest);
        
        verifyStatusCode(response, 200);
        
        UserResponse updatedUser = deserializeAsUserResponse(response);
        
        assert updatedUser.getName().equals("Neo") : "Name should be updated to 'Neo'";
        assert updatedUser.getJob().equals("The One") : "Job should be updated to 'The One'";
        assert updatedUser.getUpdatedAt() != null : "UpdatedAt timestamp should be present";
        
        log.info("User {} updated successfully at: {}", userId, updatedUser.getUpdatedAt());
    }

    // ============= PAGINATION UTILITY TESTS =============

    /**
     * Test: Navigate through pages using Pojo utilities
     * Expected: Navigate from page 1 to page 2
     */
    @Test(description = "Navigate pagination using Pojo utilities")
    @Story("Retrieve Users")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify pagination utility methods work correctly")
    public void testPaginationUtilities() {
        log.info("Starting test: Pagination utilities");
        
        // Get first page
        Response page1Response = executeGet(ApiConfig.Req_USERS);
        verifyStatusCode(page1Response, 200);
        
        UserListResponse page1 = deserializeAsUserListResponse(page1Response);
        
        assert page1.isFirstPage() : "Should be on first page";
        assert page1.hasNextPage() : "Should have next page";
        assert !page1.isLastPage() : "Should not be on last page";
        
        log.info("Page 1: {} users, Has next: {}, Is last: {}", 
                 page1.getUserCountInPage(), page1.hasNextPage(), page1.isLastPage());
        
        // Get second page
        Response page2Response = executeGetWithParam(ApiConfig.Req_USERS, "page", "2");
        verifyStatusCode(page2Response, 200);
        
        UserListResponse page2 = deserializeAsUserListResponse(page2Response);
        
        assert !page2.isFirstPage() : "Should not be on first page";
        assert page2.isLastPage() : "Should be on last page (for ReqRes, page 2 is last)";
        
        log.info("Page 2: {} users, Is last: {}", page2.getUserCountInPage(), page2.isLastPage());
    }
}

