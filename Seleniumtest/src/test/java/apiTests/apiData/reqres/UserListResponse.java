package apiTests.apiData.reqres;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * ReqRes User List Response DTO
 * Used for paginated GET /users responses
 * 
 * Pagination Fields:
 * - page: Current page number
 * - per_page: Number of users per page
 * - total: Total number of users available
 * - total_pages: Total number of pages
 * - data: List of UserResponse objects
 * 
 * Example Response:
 * {
 *   "page": 1,
 *   "per_page": 6,
 *   "total": 12,
 *   "total_pages": 2,
 *   "data": [...]
 * }
 * 
 * @author QA Team
 * @version 1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserListResponse {
    
    private Integer page;
    
    @JsonProperty("per_page")
    private Integer perPage;
    
    private Integer total;
    
    @JsonProperty("total_pages")
    private Integer totalPages;
    
    private List<UserResponse> data;

    /**
     * Check if there are more pages available
     * @return true if current page is less than total pages
     */
    public boolean hasNextPage() {
        return this.page != null && this.totalPages != null && this.page < this.totalPages;
    }

    /**
     * Check if this is the first page
     * @return true if page is 1
     */
    public boolean isFirstPage() {
        return this.page != null && this.page == 1;
    }

    /**
     * Check if this is the last page
     * @return true if page equals total_pages
     */
    public boolean isLastPage() {
        return this.page != null && this.totalPages != null && this.page.equals(this.totalPages);
    }

    /**
     * Get user count in current page
     * @return Size of data list
     */
    public int getUserCountInPage() {
        return this.data != null ? this.data.size() : 0;
    }

    /**
     * Find user by ID in current page
     * @param userId User ID to search
     * @return UserResponse if found, null otherwise
     */
    public UserResponse findUserById(Integer userId) {
        if (this.data == null) {
            return null;
        }
        return this.data.stream()
                .filter(user -> user.getId().equals(userId))
                .findFirst()
                .orElse(null);
    }

    /**
     * Find users by email in current page
     * @param email Email to search
     * @return List of matching UserResponse objects
     */
    public List<UserResponse> findUsersByEmail(String email) {
        if (this.data == null) {
            return List.of();
        }
        return this.data.stream()
                .filter(user -> user.getEmail() != null && user.getEmail().contains(email))
                .toList();
    }
}

