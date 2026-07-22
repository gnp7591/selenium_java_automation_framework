package apiTests.apiData.reqres;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

/**
 * ReqRes User Response DTO
 * Used for single user GET responses and creation responses
 * 
 * Fields:
 * - id: User ID
 * - email: User email address
 * - first_name: User's first name
 * - last_name: User's last name
 * - avatar: URL to user avatar image
 * - name: Full name (used in POST responses)
 * - job: Job title (used in POST responses)
 * - createdAt: ISO timestamp of creation
 * - updatedAt: ISO timestamp of last update
 * 
 * @author QA Team
 * @version 1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {
    
    private Integer id;
    
    @JsonProperty("email")
    private String email;
    
    @JsonProperty("first_name")
    private String firstName;
    
    @JsonProperty("last_name")
    private String lastName;
    
    private String avatar;
    
    private String name;
    
    private String job;
    
    @JsonProperty("createdAt")
    private String createdAt;
    
    @JsonProperty("updatedAt")
    private String updatedAt;
    
    // Explicit getters to ensure Lombok generation
    public Integer getId() { return id; }
    public String getEmail() { return email; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getAvatar() { return avatar; }
    public String getName() { return name; }
    public String getJob() { return job; }
    public String getCreatedAt() { return createdAt; }
    public String getUpdatedAt() { return updatedAt; }

    /**
     * Check if user is valid (contains necessary fields)
     * @return true if user has id and email, false otherwise
     */
    public boolean isValid() {
        return this.id != null && this.email != null;
    }

    /**
     * Get user's full display name
     * @return Full name if available, else user name field
     */
    public String getFullName() {
        if (this.firstName != null && this.lastName != null) {
            return String.format("%s %s", this.firstName, this.lastName);
        }
        return this.name;
    }
}

