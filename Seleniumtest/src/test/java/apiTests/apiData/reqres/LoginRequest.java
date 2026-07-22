package apiTests.apiData.reqres;

import lombok.*;

/**
 * ReqRes Login Request DTO
 * Used for POST /login operations
 * 
 * Fields:
 * - email: User email
 * - password: User password
 * 
 * Test Credentials (from ReqRes documentation):
 * - email: "eve.holt@reqres.in"
 * - password: "cityslicka"
 * 
 * @author QA Team
 * @version 1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginRequest {
    private String email;
    private String password;
    
    // Explicit getters
    public String getEmail() { return email; }
    public String getPassword() { return password; }

    /**
     * Create login request with credentials
     * @param email User email
     * @param password User password
     * @return LoginRequest object
     */
    public static LoginRequest createLogin(String email, String password) {
        LoginRequest req = new LoginRequest();
        req.email = email;
        req.password = password;
        return req;
    }

    /**
     * Create login with valid ReqRes test credentials
     * @return LoginRequest object with test credentials
     */
    public static LoginRequest createValidLogin() {
        LoginRequest req = new LoginRequest();
        req.email = "eve.holt@reqres.in";
        req.password = "cityslicka";
        return req;
    }

    /**
     * Create login with invalid credentials (missing email)
     * @return LoginRequest with only password
     */
    public static LoginRequest createInvalidLoginMissingEmail() {
        LoginRequest req = new LoginRequest();
        req.password = "cityslicka";
        return req;
    }

    /**
     * Create login with invalid credentials (missing password)
     * @return LoginRequest with only email
     */
    public static LoginRequest createInvalidLoginMissingPassword() {
        LoginRequest req = new LoginRequest();
        req.email = "eve.holt@reqres.in";
        return req;
    }
}

