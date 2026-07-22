package apiTests.tests;

import Base.AllureReportListener;
import apiTests.apiBase.ApiBaseReqRes;
import apiTests.apiData.ApiConfig;
import io.qameta.allure.*;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ReqRes API Test Suite
 * Tests for https://reqres.in public API endpoints
 * 
 * Test Coverage:
 * - GET /users - List all users with pagination
 * - GET /users/{id} - Get single user by ID
 * - POST /users - Create new user
 * - PUT /users/{id} - Update user
 * - PATCH /users/{id} - Partial update user
 * - DELETE /users/{id} - Delete user
 * - GET /users/{id}/avatar - Avatar not found scenario
 * 
 * @author QA Team
 * @version 1.0
 */
@Slf4j
@Epic("ReqRes API Automation")
@Feature("User Management Endpoints")
@Listeners(AllureReportListener.class)
public class ReqResAPITests extends ApiBaseReqRes {

    // ============= GET TESTS =============

    /**
     * Test: Retrieve all users with pagination (page 1)
     * Expected: 200 OK with user list
     */
    @Test(description = "Get all users - page 1")
    @Story("Retrieve Users")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that API returns paginated list of users on first page")
    public void testGetAllUsers() {
        log.info("Starting test: Get all users");
        
        Response response = executeGet(ApiConfig.Req_USERS);
        
        verifyStatusCode(response, 200);
        verifyResponseContains(response, "page");
        verifyResponseContains(response, "data");
        verifyJsonPathExists(response, "data");
        
        int pageNumber = (Integer) extractJsonPathValue(response, "page");
        int perPage = (Integer) extractJsonPathValue(response, "per_page");
        int total = (Integer) extractJsonPathValue(response, "total");
        
        log.info("Page: {}, Per Page: {}, Total Users: {}", pageNumber, perPage, total);
        
        assert pageNumber == 1 : "Page number should be 1";
        assert perPage > 0 : "Per page should be greater than 0";
        assert total > 0 : "Total should be greater than 0";
        
        printResponseDetails(response);
    }

    /**
     * Test: Retrieve users with specific page number
     * Expected: 200 OK with correct page data
     */
    @Test(description = "Get users with query parameter - page 2")
    @Story("Retrieve Users")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify pagination with query parameter")
    public void testGetUsersWithPagination() {
        log.info("Starting test: Get users with pagination");
        
        Response response = executeGetWithParam(ApiConfig.Req_USERS, "page", "2");
        
        verifyStatusCode(response, 200);
        verifyJsonPath(response, "page", 2);
        
        List<?> userList = extractJsonPathList(response, "data");
        log.info("Retrieved {} users on page 2", userList.size());
        
        assert !userList.isEmpty() : "User list should not be empty";
    }

    /**
     * Test: Get single user by ID
     * Expected: 200 OK with user details
     */
    @Test(description = "Get single user by ID")
    @Story("Retrieve Users")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify single user retrieval with correct structure")
    public void testGetUserById() {
        log.info("Starting test: Get user by ID");
        
        int userId = 1;
        Response response = executeGet(ApiConfig.Req_USERS + "/" + userId);
        
        verifyStatusCode(response, 200);
        verifyJsonPath(response, "data.id", userId);
        verifyJsonPathExists(response, "data.email");
        verifyJsonPathExists(response, "data.first_name");
        verifyJsonPathExists(response, "data.last_name");
        verifyJsonPathExists(response, "data.avatar");
        
        String firstName = (String) extractJsonPathValue(response, "data.first_name");
        String email = (String) extractJsonPathValue(response, "data.email");
        
        log.info("User ID: {}, Name: {}, Email: {}", userId, firstName, email);
    }

    /**
     * Test: Get non-existent user
     * Expected: 404 Not Found
     */
    @Test(description = "Get non-existent user - negative test")
    @Story("Retrieve Users")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify 404 response for invalid user ID")
    public void testGetNonExistentUser() {
        log.info("Starting test: Get non-existent user");
        
        Response response = executeGet(ApiConfig.Req_USERS + "/999");
        
        verifyStatusCode(response, 404);
        
        String responseBody = getResponseBody(response);
        assert responseBody.isEmpty() || responseBody.equals("{}") : "Response should be empty for 404";
        
        log.info("Correctly received 404 for non-existent user");
    }

    // ============= POST TESTS =============

    /**
     * Test: Create new user
     * Expected: 201 Created with generated ID and timestamp
     */
    @Test(description = "Create new user")
    @Story("Create Users")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify user creation with valid payload")
    public void testCreateUser() {
        log.info("Starting test: Create user");
        
        Map<String, Object> requestBody = createRequestBody();
        requestBody.put("name", "John Doe");
        requestBody.put("job", "QA Engineer");
        
        Response response = executePost(ApiConfig.Req_USERS, requestBody);
        
        verifyStatusCode(response, 201);
        verifyJsonPathExists(response, "id");
        verifyJsonPathExists(response, "createdAt");
        verifyJsonPath(response, "name", "John Doe");
        verifyJsonPath(response, "job", "QA Engineer");
        
        String userId = (String) extractJsonPathValue(response, "id");
        String createdAt = (String) extractJsonPathValue(response, "createdAt");
        
        log.info("User created with ID: {}, CreatedAt: {}", userId, createdAt);
    }

    /**
     * Test: Create user with minimal data
     * Expected: 201 Created
     */
    @Test(description = "Create user with minimal data")
    @Story("Create Users")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify user creation with only name field")
    public void testCreateUserMinimalData() {
        log.info("Starting test: Create user with minimal data");
        
        Map<String, Object> requestBody = createRequestBody();
        requestBody.put("name", "Jane Smith");
        
        Response response = executePost(ApiConfig.Req_USERS, requestBody);
        
        verifyStatusCode(response, 201);
        verifyJsonPath(response, "name", "Jane Smith");
        
        log.info("User created successfully with minimal data");
    }

    /**
     * Test: Create user with raw JSON
     * Expected: 201 Created
     */
    @Test(description = "Create user with raw JSON body")
    @Story("Create Users")
    @Severity(SeverityLevel.MINOR)
    @Description("Verify user creation using raw JSON string")
    public void testCreateUserRawJson() {
        log.info("Starting test: Create user with raw JSON");
        
        String jsonBody = "{ \"name\": \"Alice Wonder\", \"job\": \"Test Lead\" }";
        
        Response response = executePostRawJson(ApiConfig.Req_USERS, jsonBody);
        
        verifyStatusCode(response, 201);
        verifyJsonPath(response, "name", "Alice Wonder");
        verifyJsonPath(response, "job", "Test Lead");
        
        log.info("User created successfully from raw JSON");
    }

    // ============= PUT TESTS =============

    /**
     * Test: Update entire user object
     * Expected: 200 OK with updated data
     */
    @Test(description = "Update user with PUT")
    @Story("Update Users")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify complete user update using PUT method")
    public void testUpdateUserWithPut() {
        log.info("Starting test: Update user with PUT");
        
        int userId = 2;
        Map<String, Object> requestBody = createRequestBody();
        requestBody.put("name", "Updated Name");
        requestBody.put("job", "Senior QA Engineer");
        
        Response response = executePut(ApiConfig.Req_USERS + "/" + userId, requestBody);
        
        verifyStatusCode(response, 200);
        verifyJsonPath(response, "name", "Updated Name");
        verifyJsonPath(response, "job", "Senior QA Engineer");
        verifyJsonPathExists(response, "updatedAt");
        
        String updatedAt = (String) extractJsonPathValue(response, "updatedAt");
        log.info("User {} updated at: {}", userId, updatedAt);
    }

    // ============= PATCH TESTS =============

    /**
     * Test: Partial user update
     * Expected: 200 OK with partially updated data
     */
    @Test(description = "Update user with PATCH")
    @Story("Update Users")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify partial user update using PATCH method")
    public void testUpdateUserWithPatch() {
        log.info("Starting test: Update user with PATCH");
        
        int userId = 3;
        Map<String, Object> requestBody = createRequestBody();
        requestBody.put("job", "Automation Architect");
        
        Response response = executePatch(ApiConfig.Req_USERS + "/" + userId, requestBody);
        
        verifyStatusCode(response, 200);
        verifyJsonPath(response, "job", "Automation Architect");
        verifyJsonPathExists(response, "updatedAt");
        
        log.info("User {} partially updated", userId);
    }

    // ============= DELETE TESTS =============

    /**
     * Test: Delete user
     * Expected: 204 No Content
     */
    @Test(description = "Delete user")
    @Story("Delete Users")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify user deletion returns 204 status")
    public void testDeleteUser() {
        log.info("Starting test: Delete user");
        
        int userId = 4;
        Response response = executeDelete(ApiConfig.Req_USERS + "/" + userId);
        
        verifyStatusCode(response, 204);
        
        String responseBody = getResponseBody(response);
        assert responseBody.isEmpty() : "Delete response should have empty body";
        
        log.info("User {} deleted successfully", userId);
    }

    // ============= RESPONSE TIME TESTS =============

    /**
     * Test: Verify response time is within acceptable range
     * Expected: Response time < 2000 ms
     */
    @Test(description = "Verify response time performance")
    @Story("Performance Tests")
    @Severity(SeverityLevel.MINOR)
    @Description("Ensure API responds within acceptable time frame")
    public void testResponseTimePerformance() {
        log.info("Starting test: Response time performance");
        
        Response response = executeGet(ApiConfig.Req_USERS);
        
        verifyStatusCode(response, 200);
        
        long responseTime = getResponseTime(response);
        long maxAcceptableTime = 2000;
        
        log.info("Response received in: {} ms", responseTime);
        assert responseTime < maxAcceptableTime : 
            String.format("Response time %d ms exceeds acceptable limit %d ms", responseTime, maxAcceptableTime);
    }

    // ============= RESPONSE HEADER TESTS =============

    /**
     * Test: Verify response headers
     * Expected: Correct content-type and other headers
     */
    @Test(description = "Verify response headers")
    @Story("Header Validation")
    @Severity(SeverityLevel.NORMAL)
    @Description("Validate response contains correct headers")
    public void testResponseHeaders() {
        log.info("Starting test: Response headers");
        
        Response response = executeGet(ApiConfig.Req_USERS);
        
        verifyStatusCode(response, 200);
        
        String contentType = response.getContentType();
        log.info("Content-Type: {}", contentType);
        
        assert contentType.contains("application/json") : "Content-Type should be application/json";
    }

    // ============= ARRAY SIZE TESTS =============

    /**
     * Test: Verify user list array size
     * Expected: Correct number of users per page
     */
    @Test(description = "Verify user array size")
    @Story("Retrieve Users")
    @Severity(SeverityLevel.MINOR)
    @Description("Ensure correct number of users returned per page")
    public void testUserListArraySize() {
        log.info("Starting test: User array size");
        
        Response response = executeGet(ApiConfig.Req_USERS);
        
        verifyStatusCode(response, 200);
        
        int arraySize = (Integer) extractJsonPathValue(response, "data.size()");
        int perPage = (Integer) extractJsonPathValue(response, "per_page");
        
        log.info("Array size: {}, Per page setting: {}", arraySize, perPage);
        assert arraySize == perPage : "Array size should match per_page value";
    }
}
