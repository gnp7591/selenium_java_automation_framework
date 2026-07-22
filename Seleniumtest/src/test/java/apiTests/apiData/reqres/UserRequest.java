package apiTests.apiData.reqres;

import lombok.*;

/**
 * ReqRes User Request DTO
 * Used for POST, PUT, PATCH operations
 * 
 * Fields:
 * - name: User's full name
 * - job: User's job title
 * 
 * @author QA Team
 * @version 1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequest {
    private String name;
    private String job;
    
    // Explicit getters
    public String getName() { return name; }
    public String getJob() { return job; }

    /**
     * Create a user with name and job
     * @param name User's name
     * @param job User's job title
     * @return UserRequest object
     */
    public static UserRequest createUser(String name, String job) {
        UserRequest req = new UserRequest();
        req.name = name;
        req.job = job;
        return req;
    }

    /**
     * Create a user with only name
     * @param name User's name
     * @return UserRequest object
     */
    public static UserRequest createUserWithName(String name) {
        UserRequest req = new UserRequest();
        req.name = name;
        return req;
    }
}

