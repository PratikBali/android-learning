package in.hydra.app1.jira.api;

import in.hydra.app1.jira.models.JiraIssue;
import in.hydra.app1.jira.models.JiraProject;
import in.hydra.app1.jira.models.JiraSearchResult;
import retrofit2.Call;
import retrofit2.http.*;
import java.util.List;
import java.util.Map;

/**
 * Jira REST API Service interface using Retrofit
 */
public interface JiraApiService {
    
    /**
     * Get all projects accessible to the user
     */
    @GET("/rest/api/3/project")
    Call<List<JiraProject>> getProjects();
    
    /**
     * Get a specific project by key
     */
    @GET("/rest/api/3/project/{projectKey}")
    Call<JiraProject> getProject(@Path("projectKey") String projectKey);
    
    /**
     * Get an issue by key
     */
    @GET("/rest/api/3/issue/{issueKey}")
    Call<JiraIssue> getIssue(@Path("issueKey") String issueKey);
    
    /**
     * Create a new issue
     */
    @POST("/rest/api/3/issue")
    @Headers("Content-Type: application/json")
    Call<JiraIssue> createIssue(@Body Map<String, Object> issueData);
    
    /**
     * Update an existing issue
     */
    @PUT("/rest/api/3/issue/{issueKey}")
    @Headers("Content-Type: application/json")
    Call<Void> updateIssue(@Path("issueKey") String issueKey, @Body Map<String, Object> issueData);
    
    /**
     * Delete an issue
     */
    @DELETE("/rest/api/3/issue/{issueKey}")
    Call<Void> deleteIssue(@Path("issueKey") String issueKey);
    
    /**
     * Search for issues using JQL (Jira Query Language)
     */
    @GET("/rest/api/3/search")
    Call<JiraSearchResult> searchIssues(
            @Query("jql") String jql,
            @Query("startAt") Integer startAt,
            @Query("maxResults") Integer maxResults,
            @Query("fields") String fields
    );
    
    /**
     * Get issue transitions
     */
    @GET("/rest/api/3/issue/{issueKey}/transitions")
    Call<Map<String, Object>> getIssueTransitions(@Path("issueKey") String issueKey);
    
    /**
     * Transition an issue
     */
    @POST("/rest/api/3/issue/{issueKey}/transitions")
    @Headers("Content-Type: application/json")
    Call<Void> transitionIssue(@Path("issueKey") String issueKey, @Body Map<String, Object> transitionData);
    
    /**
     * Add comment to an issue
     */
    @POST("/rest/api/3/issue/{issueKey}/comment")
    @Headers("Content-Type: application/json")
    Call<Map<String, Object>> addComment(@Path("issueKey") String issueKey, @Body Map<String, Object> commentData);
    
    /**
     * Get comments for an issue
     */
    @GET("/rest/api/3/issue/{issueKey}/comment")
    Call<Map<String, Object>> getComments(@Path("issueKey") String issueKey);
}