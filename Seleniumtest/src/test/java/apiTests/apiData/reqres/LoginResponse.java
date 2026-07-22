package apiTests.apiData.reqres;

import lombok.*;

/**
 * ReqRes Login Response DTO
 * Used for POST /login responses
 * 
 * Success Response Fields (200 OK):
 * - token: Authentication token for subsequent requests
 * 
 * Error Response Fields (400 Bad Request):
 * - error: Error message description
 * 
 * Example Success Response:
 * {
 *   "token": "QpwL5tke4Pnpja7X4"
 * }
 * 
 * Example Error Response:
 * {
 *   "error": "Missing password"
 * }
 * 
 * @author QA Team
 * @version 1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponse {
    private String token;
    private String error;
    
    // Explicit getters
    public String getToken() { return token; }
    public String getError() { return error; }

    /**
     * Check if login was successful
     * @return true if token is present, false otherwise
     */
    public boolean isSuccessful() {
        return this.token != null && !this.token.isEmpty();
    }

    /**
     * Check if login failed with error
     * @return true if error is present and token is null
     */
    public boolean hasFailed() {
        return this.error != null && !this.error.isEmpty() && this.token == null;
    }

    /**
     * Get error message if login failed
     * @return Error message or null if login was successful
     */
    public String getErrorMessage() {
        return this.error;
    }

    /**
     * Get authentication token
     * @return Token string or null if login failed
     */
    public String getAuthToken() {
        return this.token;
    }
}


