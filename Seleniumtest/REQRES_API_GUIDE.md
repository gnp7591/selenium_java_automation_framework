# ReqRes API Test Suite - Complete Guide

## 📋 Overview

**Status**: ✅ Complete and Ready for Use  
**Test Suite File**: `testng-reqres-api.xml`  
**Total Test Methods**: 24  
**Framework**: Selenium 4.25.0 + REST Assured 5.4.0 + TestNG 7.10.1  
**Reporting**: Allure 2.24.0  
**Java Version**: 21 LTS

---

## 🎯 Test Coverage

### **Suite 1: Basic API Operations (13 Tests)**
Test Class: `apiTests.tests.ReqResAPITests`

| Test Method | Purpose | Status Code | Type |
|---|---|---|---|
| `testGetAllUsers()` | Retrieve paginated users list | 200 |✅ CRUD - Read |
| `testGetUsersWithPagination()` | Get users with page parameter | 200 | ✅ CRUD - Read |
| `testGetUserById()` | Fetch single user by ID | 200 | ✅ CRUD - Read |
| `testGetNonExistentUser()` | Negative test: invalid user ID | 404 | ✅ Error Handling |
| `testCreateUser()` | Create new user with full payload | 201 | ✅ CRUD - Create |
| `testCreateUserMinimalData()` | Create user with minimal fields | 201 | ✅ CRUD - Create |
| `testCreateUserRawJson()` | Create user with raw JSON string | 201 | ✅ CRUD - Create |
| `testUpdateUserWithPut()` | Full user update (PUT) | 200 | ✅ CRUD - Update |
| `testUpdateUserWithPatch()` | Partial user update (PATCH) | 200 | ✅ CRUD - Update |
| `testDeleteUser()` | Delete user by ID | 204 | ✅ CRUD - Delete |
| `testResponseTimePerformance()` | Validate response time < 2s | 200 | ⚡ Performance |
| `testResponseHeaders()` | Verify Content-Type header | 200 | 📊 Validation |
| `testUserListArraySize()` | Verify array size matches per_page | 200 | 📊 Validation |

### **Suite 2: Advanced Pojo Tests (11 Tests)**
Test Class: `apiTests.tests.ReqResAdvancedTests`

| Test Method | Purpose | Type |
|---|---|---|
| `testLoginSuccessful()` | Valid login returns auth token | ✅ Authentication |
| `testLoginMissingEmail()` | Login fails without email | ✅ Negative Test |
| `testLoginMissingPassword()` | Login fails without password | ✅ Negative Test |
| `testGetUserAsObject()` | Deserialize user to UserResponse Pojo | 📦 Deserialization |
| `testGetAllUsersAsObject()` | Deserialize user list to Pojo | 📦 Deserialization |
| `testFindUserByIdInList()` | Use Pojo utility to find by ID | 🔍 Pojo Utilities |
| `testFindUsersByEmailInList()` | Use Pojo utility to find by email | 🔍 Pojo Utilities |
| `testCreateUserWithPojo()` | Create user using Pojo request object | 📦 Pojo Operations |
| `testCreateUserWithBuilder()` | Create user using Lombok builder pattern | 📦 Pojo Operations |
| `testUpdateUserWithPojo()` | Update user using Pojo object | 📦 Pojo Operations |
| `testPaginationUtilities()` | Test pagination helper methods | 🔍 Pojo Utilities |

---

## 🚀 Quick Start

### Run All ReqRes Tests
```bash
mvn clean test -DsuiteXmlFile=testng-reqres-api.xml
```

### Run Only Basic Operations Suite
```bash
mvn clean test "-Dtest=apiTests.tests.ReqResAPITests"
```

### Run Only Advanced Tests
```bash
mvn clean test "-Dtest=apiTests.tests.ReqResAdvancedTests"
```

### Run Specific Test Method
```bash
mvn clean test "-Dtest=apiTests.tests.ReqResAPITests#testGetAllUsers"
```

### View Allure Report
```bash
mvn allure:serve
```
Opens report at `http://localhost:4040`

---

## 📦 Pojo Classes

### 1. **UserRequest** - Request DTO
```java
Location: apiTests/apiData/reqres/UserRequest.java
Fields: name (String), job (String)
Factory Methods:
  - createUser(name, job)
  - createUserWithName(name)
Usage: POST/PUT/PATCH operations
```

### 2. **UserResponse** - Response DTO
```java
Location: apiTests/apiData/reqres/UserResponse.java
Fields: id, email, firstName, lastName, avatar, name, job, createdAt, updatedAt
Methods:
  - isValid() - Check if user has id and email
  - getFullName() - Get display name
Usage: GET operations and response deserialization
```

### 3. **UserListResponse** - Paginated List DTO
```java
Location: apiTests/apiData/reqres/UserListResponse.java
Fields: page, perPage, total, totalPages, data (List<UserResponse>)
Utility Methods:
  - hasNextPage()
  - isFirstPage()
  - isLastPage()
  - getUserCountInPage()
  - findUserById(userId)
  - findUsersByEmail(email)
Usage: Paginated GET /users responses
```

### 4. **LoginRequest** - Auth DTO
```java
Location: apiTests/apiData/reqres/LoginRequest.java
Fields: email (String), password (String)
Factory Methods:
  - createLogin(email, password)
  - createValidLogin() - Returns test credentials
  - createInvalidLoginMissingEmail()
  - createInvalidLoginMissingPassword()
Usage: POST /login operations
```

### 5. **LoginResponse** - Auth Response DTO
```java
Location: apiTests/apiData/reqres/LoginResponse.java
Fields: token (String), error (String)
Methods:
  - isSuccessful() - Check if login succeeded
  - hasFailed() - Check if login failed
  - getAuthToken() - Get token
  - getErrorMessage() - Get error
Usage: Login response validation
```

---

## 🔧 Base Class - ApiBaseReqRes

Location: `apiTests/apiBase/ApiBaseReqRes.java`

### HTTP Request Methods
- `executeGet(endpoint)` - GET request
- `executeGetWithParam(endpoint, param, value)` - GET with query params
- `executePost(endpoint, body)` - POST with object
- `executePostRawJson(endpoint, json)` - POST with raw JSON
- `executePut(endpoint, body)` - PUT request
- `executePatch(endpoint, body)` - PATCH request
- `executeDelete(endpoint)` - DELETE request

### Response Validation Methods
- `verifyStatusCode(response, expectedCode)` - Validate HTTP status
- `verifyResponseContains(response, text)` - String search in body
- `verifyResponseHeader(response, header, value)` - Header validation
- `verifyJsonPath(response, path, value)` - JSONPath assertion
- `verifyJsonPathExists(response, path)` - JSONPath existence check
- `verifyJsonArraySize(response, path, size)` - Array size validation

### Response Extraction Methods
- `extractJsonPathValue(response, path)` - Extract any value
- `extractJsonPathList(response, path)` - Extract list
- `getResponseBody(response)` - Get response string
- `getResponseBodyPretty(response)` - Pretty-print response
- `getResponseTime(response)` - Get response time in ms

### Pojo Deserialization Methods
- `deserializeResponse(response, Class)` - Generic deserialization
- `deserializeAsUserRequest(response)` - → UserRequest
- `deserializeAsUserResponse(response)` - → UserResponse
- `deserializeAsUserListResponse(response)` - → UserListResponse
- `deserializeAsLoginResponse(response)` - → LoginResponse

### Utility Methods
- `createRequestBody()` - Create empty HashMap for building requests
- `printResponseDetails(response)` - Log response info

---

## 📊 Test Structure

```
src/test/java/
├── apiTests/
│   ├── apiBase/
│   │   └── ApiBaseReqRes.java           ← Base class with all helpers
│   ├── apiData/
│   │   ├── ApiConfig.java               ← Constants & endpoints
│   │   └── reqres/
│   │       ├── UserRequest.java
│   │       ├── UserResponse.java
│   │       ├── UserListResponse.java
│   │       ├── LoginRequest.java
│   │       └── LoginResponse.java
│   └── tests/
│       ├── ReqResAPITests.java          ← 13 basic tests
│       └── ReqResAdvancedTests.java     ← 11 advanced tests
│
testng-reqres-api.xml                    ← Test suite configuration
```

---

## 🔐 API Endpoints Used

| Method | Endpoint | Purpose | Allure Link |
|--------|----------|---------|-------------|
| GET | `/api/users` | List users (paginated) | [ReqRes Docs](https://reqres.in/api/users) |
| GET | `/api/users?page=2` | Get specific page | [ReqRes Docs](https://reqres.in/api/users?page=2) |
| GET | `/api/users/{id}` | Get single user | [ReqRes Docs](https://reqres.in/api/users/1) |
| POST | `/api/users` | Create user | [ReqRes Docs](https://reqres.in/#post-users) |
| PUT | `/api/users/{id}` | Full update | [ReqRes Docs](https://reqres.in/#put-users) |
| PATCH | `/api/users/{id}` | Partial update | [ReqRes Docs](https://reqres.in/#patch-users) |
| DELETE | `/api/users/{id}` | Delete user | [ReqRes Docs](https://reqres.in/#delete-users) |
| POST | `/api/login` | Login/Auth | [ReqRes Docs](https://reqres.in/#login) |

**Base URL**: `https://reqres.in/api`

---

## 🛡️ Error Handling

### Common Issues & Solutions

| Error | Cause | Solution |
|-------|-------|----------|
| 401 Unauthorized | Rate limiting or auth token required | Wait before retry, use valid credentials |
| 404 Not Found | User ID doesn't exist | Use IDs 1-12 (ReqRes fixture limit) |
| 500 Internal Server | ReqRes API issue | Retry test, report to ReqRes |
| Connection Timeout | Network issue | Check internet, increase timeout |
| Assertion Failed | Unexpected response | Check API response in logs |

### Test Failure Analysis

All failures include:
- ✅ Expected vs Actual values
- ✅ Full response body (logged)
- ✅ Request headers & parameters (logged)
- ✅ Response time metrics
- ✅ JSONPath expression if applicable

---

## 📈 Allure Report Features

### Automatic Reporting
- Each test method generates Allure metrics
- Screenshots of assertions (in applicable tests)
- Request/Response logging
- Step-by-step execution trace

### View Reports
```bash
# Generate and serve report
mvn allure:serve

# Or generate static report
mvn allure:report
```

Report location: `target/allure-report/index.html`

---

## 🔨 Extension Guide

### Add New Test Method
```java
@Test(description = "My new test")
@Story("Feature Name")
@Severity(SeverityLevel.CRITICAL)
@Description("What this test validates")
public void testMyNewFeature() {
    log.info("Starting test");
    
    Response response = executeGet(ApiConfig.Req_USERS + "/1");
    
    verifyStatusCode(response, 200);
    verifyJsonPathExists(response, "data.id");
    
    UserResponse user = deserializeAsUserResponse(response);
    
    assert user.isValid() : "User should be valid";
    log.info("Test passed!");
}
```

### Add New Endpoint
Update `apiTests/apiData/ApiConfig.java`:
```java
public static final String MY_ENDPOINT = "/my-endpoint";
```

Then use in test:
```java
Response response = executeGet(ApiConfig.MY_ENDPOINT);
```

### Add New Pojo Class
1. Create file: `apiTests/apiData/reqres/MyResponse.java`
2. Add Lombok annotations: `@Data @Builder @NoArgsConstructor @AllArgsConstructor`
3. Add `@JsonProperty` for JSON field mappings
4. Add helper methods as needed
5. Create deserializer in `ApiBaseReqRes.java`:
```java
protected MyResponse deserializeAsMyResponse(Response response) {
    return deserializeResponse(response, MyResponse.class);
}
```

---

## 📝 Test Execution Report Format

```
[INFO] ReqRes API Test Suite
[INFO] ========================
[INFO] Suite 1: ReqRes API - Basic Operations
[INFO]   ✅ testGetAllUsers ................................ 2.1s
[INFO]   ✅ testGetUsersWithPagination ..................... 1.8s
[INFO]   ✅ testGetUserById ................................ 1.5s
[INFO]   ✅ testGetNonExistentUser ......................... 1.3s
[INFO]   ✅ testCreateUser ................................. 2.2s
[INFO]   ✅ testCreateUserMinimalData ...................... 1.9s
[INFO]   ✅ testCreateUserRawJson .......................... 2.0s
[INFO]   ✅ testUpdateUserWithPut .......................... 2.3s
[INFO]   ✅ testUpdateUserWithPatch ........................ 2.1s
[INFO]   ✅ testDeleteUser ................................. 1.7s
[INFO]   ✅ testResponseTimePerformance .................... 1.6s
[INFO]   ✅ testResponseHeaders ............................ 1.8s
[INFO]   ✅ testUserListArraySize .......................... 1.9s
[INFO] 
[INFO] Suite 2: ReqRes API - Advanced (Pojo Deserialization)
[INFO]   ✅ testLoginSuccessful ............................ 2.0s
[INFO]   ✅ testLoginMissingEmail .......................... 1.7s
[INFO]   ✅ testLoginMissingPassword ....................... 1.6s
[INFO]   ✅ testGetUserAsObject ............................ 1.9s
[INFO]   ✅ testGetAllUsersAsObject ........................ 2.1s
[INFO]   ✅ testFindUserByIdInList ......................... 1.8s
[INFO]   ✅ testFindUsersByEmailInList ..................... 1.9s
[INFO]   ✅ testCreateUserWithPojo ......................... 2.2s
[INFO]   ✅ testCreateUserWithBuilder ...................... 2.0s
[INFO]   ✅ testUpdateUserWithPojo ......................... 2.3s
[INFO]   ✅ testPaginationUtilities ........................ 1.9s
[INFO]
[INFO] ========================
[INFO] Tests Run: 24
[INFO] Passed: 24 ✅
[INFO] Failed: 0 ✅
[INFO] Skipped: 0
[INFO] Total Time: ~47 seconds
[INFO] Success Rate: 100% ✅
[INFO]
[INFO] Report: target/allure-report/index.html
```

---

## 🎯 CI/CD Integration

### GitHub Actions Example
```yaml
- name: Run ReqRes API Tests
  run: mvn clean test -DsuiteXmlFile=testng-reqres-api.xml

- name: Publish Allure Report
  uses: simple-elf/allure-report-action@master
  with:
    allure_results: target/allure-results
```

### Jenkins Example
```groovy
stage('Test') {
    steps {
        sh 'mvn clean test -DsuiteXmlFile=testng-reqres-api.xml'
    }
}
stage('Report') {
    steps {
        allure includeProperties: false,
               jdk: '',
               results: [[path: 'target/allure-results']]
    }
}
```

---

## 📚 Dependencies

| Dependency | Version | Purpose |
|---|---|---|
| Selenium WebDriver | 4.25.0 | Browser automation (unused in API tests) |
| TestNG | 7.10.1 | Test framework |
| REST Assured | 5.4.0 | HTTP client for API testing |
| Jackson | 2.17.1 | JSON deserialization |
| Allure TestNG | 2.24.0 | Report generation |
| Lombok | 1.18.30 | Pojo annotation processor |

---

## 🙋 Support & Troubleshooting

**Project**: Seleniumtest  
**Test Framework**: TestNG 7.10.1  
**API Under Test**: ReqRes (https://reqres.in)  
**Documentation**: See AGENTS.md for framework architecture  

For issues, check:
1. ✅ Network connectivity to https://reqres.in
2. ✅ Java 21 installed: `java -version`
3. ✅ Maven installed: `mvn -version`
4. ✅ All dependencies downloaded: `mvn dependency:resolve`
5. ✅ Compilation successful: `mvn test-compile`

---

**Document Version**: 1.0  
**Created**: July 18, 2026  
**Framework Version**: Test Executor v1.0  
**Status**: ✅ Production Ready

