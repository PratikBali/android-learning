package in.hydra.app1.jira;

/**
 * Jira configuration class to store connection details
 */
public class JiraConfig {
    
    // TODO: Replace these with your organization's Jira details
    public static final String JIRA_BASE_URL = "https://your-organization.atlassian.net";
    
    // API endpoints
    public static final String API_VERSION = "/rest/api/3";
    public static final String AUTH_ENDPOINT = "/rest/auth/1/session";
    public static final String ISSUES_ENDPOINT = API_VERSION + "/issue";
    public static final String PROJECTS_ENDPOINT = API_VERSION + "/project";
    public static final String SEARCH_ENDPOINT = API_VERSION + "/search";
    
    // Authentication types
    public enum AuthType {
        BASIC_AUTH,     // Username/Password or Email/API Token
        OAUTH,          // OAuth 2.0
        PAT             // Personal Access Token
    }
    
    // Default configuration
    public static final AuthType DEFAULT_AUTH_TYPE = AuthType.BASIC_AUTH;
    public static final int CONNECT_TIMEOUT = 30; // seconds
    public static final int READ_TIMEOUT = 30; // seconds
    
    // Headers
    public static final String CONTENT_TYPE = "application/json";
    public static final String ACCEPT = "application/json";
    
    private JiraConfig() {
        // Utility class
    }
}