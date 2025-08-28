package in.hydra.app1.jira;

import android.util.Base64;
import in.hydra.app1.jira.api.JiraApiService;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/**
 * Jira API Client class
 * This class handles the creation and configuration of the Jira API service
 */
public class JiraClient {
    
    private static JiraClient instance;
    private JiraApiService apiService;
    private String baseUrl;
    private String username;
    private String apiToken;
    
    private JiraClient() {
        // Private constructor for singleton
    }
    
    /**
     * Get singleton instance of JiraClient
     */
    public static synchronized JiraClient getInstance() {
        if (instance == null) {
            instance = new JiraClient();
        }
        return instance;
    }
    
    /**
     * Initialize the Jira client with credentials
     * 
     * @param baseUrl Your Jira instance URL (e.g., https://your-org.atlassian.net)
     * @param username Your Jira username/email
     * @param apiToken Your Jira API token
     */
    public void initialize(String baseUrl, String username, String apiToken) {
        this.baseUrl = baseUrl;
        this.username = username;
        this.apiToken = apiToken;
        
        createApiService();
    }
    
    /**
     * Create and configure the Retrofit API service
     */
    private void createApiService() {
        // Create logging interceptor for debugging
        HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        
        // Create authentication interceptor
        Interceptor authInterceptor = new Interceptor() {
            @Override
            public Response intercept(Chain chain) throws IOException {
                Request originalRequest = chain.request();
                
                // Create basic auth header
                String credentials = username + ":" + apiToken;
                String basicAuth = "Basic " + Base64.encodeToString(credentials.getBytes(), Base64.NO_WRAP);
                
                Request authenticatedRequest = originalRequest.newBuilder()
                        .header("Authorization", basicAuth)
                        .header("Accept", JiraConfig.ACCEPT)
                        .header("Content-Type", JiraConfig.CONTENT_TYPE)
                        .build();
                
                return chain.proceed(authenticatedRequest);
            }
        };
        
        // Create OkHttp client with interceptors
        OkHttpClient okHttpClient = new OkHttpClient.Builder()
                .addInterceptor(authInterceptor)
                .addInterceptor(loggingInterceptor)
                .connectTimeout(JiraConfig.CONNECT_TIMEOUT, TimeUnit.SECONDS)
                .readTimeout(JiraConfig.READ_TIMEOUT, TimeUnit.SECONDS)
                .build();
        
        // Create Retrofit instance
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(baseUrl)
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        
        // Create API service
        apiService = retrofit.create(JiraApiService.class);
    }
    
    /**
     * Get the API service instance
     */
    public JiraApiService getApiService() {
        if (apiService == null) {
            throw new IllegalStateException("JiraClient not initialized. Call initialize() first.");
        }
        return apiService;
    }
    
    /**
     * Check if client is initialized
     */
    public boolean isInitialized() {
        return apiService != null && baseUrl != null && username != null && apiToken != null;
    }
    
    /**
     * Get base URL
     */
    public String getBaseUrl() {
        return baseUrl;
    }
    
    /**
     * Get username
     */
    public String getUsername() {
        return username;
    }
}