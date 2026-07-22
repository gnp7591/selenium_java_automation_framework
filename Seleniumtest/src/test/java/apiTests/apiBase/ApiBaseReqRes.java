package apiTests.apiBase;

import Base.AllureReportListener;
import apiTests.apiData.ApiConfig;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;

/**
 * Base class for ReqRes API (https://reqres.in) independent test automation.
 * Provides helper methods for HTTP operations and response validations.
 * 
 * Architecture:
 * - Request methods: executeGet(), executePost(), executePut(), executePatch(), executeDelete()
 * - Validation helpers: verifyStatusCode(), verifyJsonPath(), verifyResponseHeader()
 * - Extraction helpers: extractJsonPathValue(), getResponseBody()
 * - Logging: Full request/response logging + Allure integration
 * 
 * Usage:
 * class MyReqResTest extends ApiBaseReqRes {
 *     @Test
 *     public void testGetUsers() {
 *         Response response = executeGet(ApiConfig.Req_USERS);
 *         verifyStatusCode(response, 200);
 *     }
 * }
 */
@Slf4j
@Epic("API Automation Tests - ReqRes")
@Feature("ReqRes API Base Class - Independent Testing")
@Listeners(AllureReportListener.class)
public class ApiBaseReqRes {

    protected RequestSpecification reqSpec;
    protected static final int RESPONSE_TIMEOUT_MS = 5000;
    protected static final int CONNECTION_TIMEOUT_MS = 3000;

    @BeforeClass
    public void setup() {
        log.info("Initializing ReqRes API base specification...");
        
        reqSpec = new RequestSpecBuilder()
                .setBaseUri(ApiConfig.BASE_URL_REQ)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addFilter(new RequestLoggingFilter())
                .addFilter(new ResponseLoggingFilter())
                .setRelaxedHTTPSValidation()
                .build();
        
        RestAssured.requestSpecification = reqSpec;
        log.info("ReqRes API base specification initialized successfully: {}", ApiConfig.BASE_URL_REQ);
    }

    // ============= HTTP REQUEST METHODS =============

    /**
     * Execute GET request and return response
     * @param endpoint API endpoint (e.g., "/users/1")
     * @return Response object
     */
    @Step("Execute GET request to {endpoint}")
    protected Response executeGet(String endpoint) {
        log.debug("Executing GET request to: {}", endpoint);
        return RestAssured.given(reqSpec)
                .when()
                .get(endpoint)
                .then()
                .log().all()
                .extract()
                .response();
    }

    /**
     * Execute GET request with query parameters
     * @param endpoint API endpoint
     * @param queryParam Parameter name
     * @param queryValue Parameter value
     * @return Response object
     */
    @Step("Execute GET request to {endpoint} with query param {queryParam}={queryValue}")
    protected Response executeGetWithParam(String endpoint, String queryParam, String queryValue) {
        log.debug("Executing GET request to: {} with param: {}={}", endpoint, queryParam, queryValue);
        return RestAssured.given(reqSpec)
                .queryParam(queryParam, queryValue)
                .when()
                .get(endpoint)
                .then()
                .log().all()
                .extract()
                .response();
    }

    /**
     * Execute POST request with JSON body
     * @param endpoint API endpoint
     * @param body Request body (Map or Pojo)
     * @return Response object
     */
    @Step("Execute POST request to {endpoint}")
    protected Response executePost(String endpoint, Object body) {
        log.debug("Executing POST request to: {} with body: {}", endpoint, body);
        return RestAssured.given(reqSpec)
                .body(body)
                .when()
                .post(endpoint)
                .then()
                .log().all()
                .extract()
                .response();
    }

    /**
     * Execute POST request with raw JSON string
     * @param endpoint API endpoint
     * @param jsonBody Raw JSON string
     * @return Response object
     */
    @Step("Execute POST request to {endpoint} with raw JSON")
    protected Response executePostRawJson(String endpoint, String jsonBody) {
        log.debug("Executing POST request to: {} with raw JSON: {}", endpoint, jsonBody);
        return RestAssured.given(reqSpec)
                .body(jsonBody)
                .when()
                .post(endpoint)
                .then()
                .log().all()
                .extract()
                .response();
    }

    /**
     * Execute PUT request
     * @param endpoint API endpoint
     * @param body Request body
     * @return Response object
     */
    @Step("Execute PUT request to {endpoint}")
    protected Response executePut(String endpoint, Object body) {
        log.debug("Executing PUT request to: {}", endpoint);
        return RestAssured.given(reqSpec)
                .body(body)
                .when()
                .put(endpoint)
                .then()
                .log().all()
                .extract()
                .response();
    }

    /**
     * Execute PATCH request
     * @param endpoint API endpoint
     * @param body Request body
     * @return Response object
     */
    @Step("Execute PATCH request to {endpoint}")
    protected Response executePatch(String endpoint, Object body) {
        log.debug("Executing PATCH request to: {}", endpoint);
        return RestAssured.given(reqSpec)
                .body(body)
                .when()
                .patch(endpoint)
                .then()
                .log().all()
                .extract()
                .response();
    }

    /**
     * Execute DELETE request
     * @param endpoint API endpoint
     * @return Response object
     */
    @Step("Execute DELETE request to {endpoint}")
    protected Response executeDelete(String endpoint) {
        log.debug("Executing DELETE request to: {}", endpoint);
        return RestAssured.given(reqSpec)
                .when()
                .delete(endpoint)
                .then()
                .log().all()
                .extract()
                .response();
    }

    // ============= RESPONSE VALIDATION METHODS =============

    /**
     * Verify response status code
     * @param response Response object
     * @param expectedStatusCode Expected HTTP status code
     */
    @Step("Verify response status code is {expectedStatusCode}")
    protected void verifyStatusCode(Response response, int expectedStatusCode) {
        int actualStatusCode = response.getStatusCode();
        log.info("Expected status code: {}, Actual status code: {}", expectedStatusCode, actualStatusCode);
        assert actualStatusCode == expectedStatusCode : 
            String.format("Status code mismatch. Expected: %d, Actual: %d", expectedStatusCode, actualStatusCode);
    }

    /**
     * Verify response contains expected text
     * @param response Response object
     * @param expectedText Text to verify in response body
     */
    @Step("Verify response contains: {expectedText}")
    protected void verifyResponseContains(Response response, String expectedText) {
        String responseBody = response.getBody().asString();
        assert responseBody.contains(expectedText) : 
            String.format("Response does not contain expected text: %s\nActual response: %s", expectedText, responseBody);
        log.info("Response contains expected text: {}", expectedText);
    }

    /**
     * Verify response header exists and matches expected value
     * @param response Response object
     * @param headerName Header name
     * @param expectedValue Expected header value
     */
    @Step("Verify response header {headerName} equals {expectedValue}")
    protected void verifyResponseHeader(Response response, String headerName, String expectedValue) {
        String actualValue = response.getHeader(headerName);
        assert actualValue != null && actualValue.equals(expectedValue) : 
            String.format("Header '%s' expected: %s, but got: %s", headerName, expectedValue, actualValue);
        log.info("Header verification passed: {} = {}", headerName, expectedValue);
    }

    /**
     * Verify response JSON path value
     * @param response Response object
     * @param jsonPath JSONPath expression (e.g., "data.id")
     * @param expectedValue Expected value at JSONPath
     */
    @Step("Verify JSON path {jsonPath} equals {expectedValue}")
    protected void verifyJsonPath(Response response, String jsonPath, Object expectedValue) {
        Object actualValue = response.jsonPath().get(jsonPath);
        assert actualValue != null && actualValue.equals(expectedValue) : 
            String.format("JSONPath '%s' expected: %s, but got: %s", jsonPath, expectedValue, actualValue);
        log.info("JSONPath verification passed: {} = {}", jsonPath, expectedValue);
    }

    /**
     * Verify response JSON path exists (non-null)
     * @param response Response object
     * @param jsonPath JSONPath expression
     */
    @Step("Verify JSON path {jsonPath} exists")
    protected void verifyJsonPathExists(Response response, String jsonPath) {
        Object actualValue = response.jsonPath().get(jsonPath);
        assert actualValue != null : 
            String.format("JSONPath '%s' should exist but was null", jsonPath);
        log.info("JSONPath exists: {}", jsonPath);
    }

    /**
     * Verify response contains JSON array at path with expected size
     * @param response Response object
     * @param jsonPath JSONPath to array
     * @param expectedSize Expected array size
     */
    @Step("Verify JSON array {jsonPath} has size {expectedSize}")
    protected void verifyJsonArraySize(Response response, String jsonPath, int expectedSize) {
        int actualSize = response.jsonPath().getList(jsonPath).size();
        assert actualSize == expectedSize : 
            String.format("JSONPath '%s' array size expected: %d, but got: %d", jsonPath, expectedSize, actualSize);
        log.info("JSONPath array size verified: {} = {}", jsonPath, expectedSize);
    }

    // ============= RESPONSE EXTRACTION METHODS =============

    /**
     * Extract value from response using JSONPath
     * @param response Response object
     * @param jsonPath JSONPath expression
     * @return Extracted value
     */
    @Step("Extract value from JSONPath: {jsonPath}")
    protected Object extractJsonPathValue(Response response, String jsonPath) {
        Object value = response.jsonPath().get(jsonPath);
        log.debug("Extracted value from JSONPath '{}': {}", jsonPath, value);
        return value;
    }

    /**
     * Extract list from response using JSONPath
     * @param response Response object
     * @param jsonPath JSONPath expression
     * @return Extracted list
     */
    @Step("Extract list from JSONPath: {jsonPath}")
    protected java.util.List<?> extractJsonPathList(Response response, String jsonPath) {
        java.util.List<?> list = response.jsonPath().getList(jsonPath);
        log.debug("Extracted list from JSONPath '{}' with size: {}", jsonPath, list.size());
        return list;
    }

    /**
     * Get response body as string
     * @param response Response object
     * @return Response body string
     */
    protected String getResponseBody(Response response) {
        return response.getBody().asString();
    }

    /**
     * Get response body as pretty-printed string
     * @param response Response object
     * @return Pretty-printed response body
     */
    protected String getResponseBodyPretty(Response response) {
        return response.getBody().prettyPrint();
    }

    /**
     * Get response time in milliseconds
     * @param response Response object
     * @return Response time in ms
     */
    protected long getResponseTime(Response response) {
        return response.getTime();
    }

    // ============= UTILITY METHODS =============

    /**
     * Print response details to log
     * @param response Response object
     */
    @Step("Print response details")
    protected void printResponseDetails(Response response) {
        log.info("=== Response Details ===");
        log.info("Status Code: {}", response.getStatusCode());
        log.info("Content-Type: {}", response.getContentType());
        log.info("Response Time: {} ms", response.getTime());
        log.info("Response Body:\n{}", response.getBody().prettyPrint());
        log.info("=== End Response Details ===");
    }

    /**
     * Create a simple request body as a Map
     * @return Empty HashMap for building request body
     */
    protected java.util.Map<String, Object> createRequestBody() {
        return new java.util.HashMap<>();
    }

    // ============= POJO DESERIALIZATION METHODS =============

    /**
     * Deserialize response to Pojo class
     * @param response Response object
     * @param targetClass Target Pojo class to deserialize into
     * @return Deserialized object of targetClass type
     */
    @Step("Deserialize response to {targetClass}")
    protected <T> T deserializeResponse(Response response, Class<T> targetClass) {
        log.debug("Deserializing response to class: {}", targetClass.getSimpleName());
        T deserializedObject = response.as(targetClass);
        log.debug("Successfully deserialized to: {}", targetClass.getSimpleName());
        return deserializedObject;
    }

    /**
     * Deserialize response as UserRequest Pojo
     * @param response Response object
     * @return UserRequest object
     */
    protected apiTests.apiData.reqres.UserRequest deserializeAsUserRequest(Response response) {
        return deserializeResponse(response, apiTests.apiData.reqres.UserRequest.class);
    }

    /**
     * Deserialize response as UserResponse Pojo
     * @param response Response object
     * @return UserResponse object
     */
    protected apiTests.apiData.reqres.UserResponse deserializeAsUserResponse(Response response) {
        return deserializeResponse(response, apiTests.apiData.reqres.UserResponse.class);
    }

    /**
     * Deserialize response as UserListResponse Pojo (for paginated users)
     * @param response Response object
     * @return UserListResponse object
     */
    protected apiTests.apiData.reqres.UserListResponse deserializeAsUserListResponse(Response response) {
        return deserializeResponse(response, apiTests.apiData.reqres.UserListResponse.class);
    }

    /**
     * Deserialize response as LoginResponse Pojo
     * @param response Response object
     * @return LoginResponse object
     */
    protected apiTests.apiData.reqres.LoginResponse deserializeAsLoginResponse(Response response) {
        return deserializeResponse(response, apiTests.apiData.reqres.LoginResponse.class);
    }
}
