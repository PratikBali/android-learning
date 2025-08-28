package in.hydra.app1.jira;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import in.hydra.app1.jira.api.JiraApiService;
import in.hydra.app1.jira.models.*;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Jira Manager class for high-level operations
 * This class provides convenient methods for common Jira operations
 */
public class JiraManager {
    
    private static final String TAG = "JiraManager";
    private static final String PREFS_NAME = "jira_prefs";
    private static final String PREF_BASE_URL = "base_url";
    private static final String PREF_USERNAME = "username";
    private static final String PREF_API_TOKEN = "api_token";
    
    private Context context;
    private JiraClient jiraClient;
    private SharedPreferences preferences;
    
    public JiraManager(Context context) {
        this.context = context;
        this.jiraClient = JiraClient.getInstance();
        this.preferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }
    
    /**
     * Interface for callback operations
     */
    public interface JiraCallback<T> {
        void onSuccess(T result);
        void onError(String error);
    }
    
    /**
     * Save Jira credentials securely
     */
    public void saveCredentials(String baseUrl, String username, String apiToken) {
        SharedPreferences.Editor editor = preferences.edit();
        editor.putString(PREF_BASE_URL, baseUrl);
        editor.putString(PREF_USERNAME, username);
        editor.putString(PREF_API_TOKEN, apiToken);
        editor.apply();
        
        // Initialize client with credentials
        jiraClient.initialize(baseUrl, username, apiToken);
    }
    
    /**
     * Load saved credentials and initialize client
     */
    public boolean loadCredentials() {
        String baseUrl = preferences.getString(PREF_BASE_URL, null);
        String username = preferences.getString(PREF_USERNAME, null);
        String apiToken = preferences.getString(PREF_API_TOKEN, null);
        
        if (baseUrl != null && username != null && apiToken != null) {
            jiraClient.initialize(baseUrl, username, apiToken);
            return true;
        }
        return false;
    }
    
    /**
     * Clear saved credentials
     */
    public void clearCredentials() {
        preferences.edit().clear().apply();
    }
    
    /**
     * Check if credentials are saved
     */
    public boolean hasCredentials() {
        return preferences.contains(PREF_BASE_URL) && 
               preferences.contains(PREF_USERNAME) && 
               preferences.contains(PREF_API_TOKEN);
    }
    
    /**
     * Get all projects
     */
    public void getProjects(JiraCallback<List<JiraProject>> callback) {
        if (!jiraClient.isInitialized()) {
            callback.onError("Jira client not initialized");
            return;
        }
        
        JiraApiService apiService = jiraClient.getApiService();
        Call<List<JiraProject>> call = apiService.getProjects();
        
        call.enqueue(new Callback<List<JiraProject>>() {
            @Override
            public void onResponse(Call<List<JiraProject>> call, Response<List<JiraProject>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Failed to get projects: " + response.message());
                }
            }
            
            @Override
            public void onFailure(Call<List<JiraProject>> call, Throwable t) {
                Log.e(TAG, "Error getting projects", t);
                callback.onError("Network error: " + t.getMessage());
            }
        });
    }
    
    /**
     * Get a specific project
     */
    public void getProject(String projectKey, JiraCallback<JiraProject> callback) {
        if (!jiraClient.isInitialized()) {
            callback.onError("Jira client not initialized");
            return;
        }
        
        JiraApiService apiService = jiraClient.getApiService();
        Call<JiraProject> call = apiService.getProject(projectKey);
        
        call.enqueue(new Callback<JiraProject>() {
            @Override
            public void onResponse(Call<JiraProject> call, Response<JiraProject> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Failed to get project: " + response.message());
                }
            }
            
            @Override
            public void onFailure(Call<JiraProject> call, Throwable t) {
                Log.e(TAG, "Error getting project", t);
                callback.onError("Network error: " + t.getMessage());
            }
        });
    }
    
    /**
     * Get an issue by key
     */
    public void getIssue(String issueKey, JiraCallback<JiraIssue> callback) {
        if (!jiraClient.isInitialized()) {
            callback.onError("Jira client not initialized");
            return;
        }
        
        JiraApiService apiService = jiraClient.getApiService();
        Call<JiraIssue> call = apiService.getIssue(issueKey);
        
        call.enqueue(new Callback<JiraIssue>() {
            @Override
            public void onResponse(Call<JiraIssue> call, Response<JiraIssue> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Failed to get issue: " + response.message());
                }
            }
            
            @Override
            public void onFailure(Call<JiraIssue> call, Throwable t) {
                Log.e(TAG, "Error getting issue", t);
                callback.onError("Network error: " + t.getMessage());
            }
        });
    }
    
    /**
     * Search issues using JQL
     */
    public void searchIssues(String jql, JiraCallback<JiraSearchResult> callback) {
        searchIssues(jql, null, null, callback);
    }
    
    /**
     * Search issues with pagination
     */
    public void searchIssues(String jql, Integer startAt, Integer maxResults, JiraCallback<JiraSearchResult> callback) {
        if (!jiraClient.isInitialized()) {
            callback.onError("Jira client not initialized");
            return;
        }
        
        JiraApiService apiService = jiraClient.getApiService();
        Call<JiraSearchResult> call = apiService.searchIssues(jql, startAt, maxResults, null);
        
        call.enqueue(new Callback<JiraSearchResult>() {
            @Override
            public void onResponse(Call<JiraSearchResult> call, Response<JiraSearchResult> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Failed to search issues: " + response.message());
                }
            }
            
            @Override
            public void onFailure(Call<JiraSearchResult> call, Throwable t) {
                Log.e(TAG, "Error searching issues", t);
                callback.onError("Network error: " + t.getMessage());
            }
        });
    }
    
    /**
     * Create a simple issue
     */
    public void createIssue(String projectKey, String issueType, String summary, String description, JiraCallback<JiraIssue> callback) {
        if (!jiraClient.isInitialized()) {
            callback.onError("Jira client not initialized");
            return;
        }
        
        // Create issue data map
        Map<String, Object> issueData = new HashMap<>();
        Map<String, Object> fields = new HashMap<>();
        
        // Project
        Map<String, Object> project = new HashMap<>();
        project.put("key", projectKey);
        fields.put("project", project);
        
        // Issue Type
        Map<String, Object> issueTypeMap = new HashMap<>();
        issueTypeMap.put("name", issueType);
        fields.put("issuetype", issueTypeMap);
        
        // Summary and Description
        fields.put("summary", summary);
        fields.put("description", description);
        
        issueData.put("fields", fields);
        
        JiraApiService apiService = jiraClient.getApiService();
        Call<JiraIssue> call = apiService.createIssue(issueData);
        
        call.enqueue(new Callback<JiraIssue>() {
            @Override
            public void onResponse(Call<JiraIssue> call, Response<JiraIssue> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Failed to create issue: " + response.message());
                }
            }
            
            @Override
            public void onFailure(Call<JiraIssue> call, Throwable t) {
                Log.e(TAG, "Error creating issue", t);
                callback.onError("Network error: " + t.getMessage());
            }
        });
    }
    
    /**
     * Add comment to an issue
     */
    public void addComment(String issueKey, String comment, JiraCallback<Map<String, Object>> callback) {
        if (!jiraClient.isInitialized()) {
            callback.onError("Jira client not initialized");
            return;
        }
        
        Map<String, Object> commentData = new HashMap<>();
        commentData.put("body", comment);
        
        JiraApiService apiService = jiraClient.getApiService();
        Call<Map<String, Object>> call = apiService.addComment(issueKey, commentData);
        
        call.enqueue(new Callback<Map<String, Object>>() {
            @Override
            public void onResponse(Call<Map<String, Object>> call, Response<Map<String, Object>> response) {
                if (response.isSuccessful()) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Failed to add comment: " + response.message());
                }
            }
            
            @Override
            public void onFailure(Call<Map<String, Object>> call, Throwable t) {
                Log.e(TAG, "Error adding comment", t);
                callback.onError("Network error: " + t.getMessage());
            }
        });
    }
}