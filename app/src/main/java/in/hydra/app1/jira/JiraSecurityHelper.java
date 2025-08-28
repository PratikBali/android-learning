package in.hydra.app1.jira;

import android.content.Context;
import android.util.Log;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Pattern;

/**
 * Security helper class for Jira integration
 * Provides security-related utilities and validation
 */
public class JiraSecurityHelper {
    
    private static final String TAG = "JiraSecurityHelper";
    
    // URL validation pattern
    private static final Pattern URL_PATTERN = Pattern.compile(
            "^https://[a-zA-Z0-9]([a-zA-Z0-9\\-]{0,61}[a-zA-Z0-9])?\\.[a-zA-Z]{2,}(/.*)?$"
    );
    
    // Email validation pattern
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"
    );
    
    // API Token pattern (Atlassian tokens are usually 24 characters)
    private static final Pattern API_TOKEN_PATTERN = Pattern.compile(
            "^[a-zA-Z0-9]{20,}$"
    );
    
    private JiraSecurityHelper() {
        // Utility class
    }
    
    /**
     * Validate Jira base URL
     * @param baseUrl The base URL to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidJiraUrl(String baseUrl) {
        if (baseUrl == null || baseUrl.trim().isEmpty()) {
            return false;
        }
        
        // Remove trailing slash if present
        String url = baseUrl.trim();
        if (url.endsWith("/")) {
            url = url.substring(0, url.length() - 1);
        }
        
        // Check if it's a valid HTTPS URL
        if (!url.startsWith("https://")) {
            return false;
        }
        
        // Check if it matches Atlassian domain pattern or custom domain
        return URL_PATTERN.matcher(url).matches() || 
               url.matches("^https://[a-zA-Z0-9\\-]+\\.atlassian\\.net$");
    }
    
    /**
     * Validate email address
     * @param email The email to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email.trim()).matches();
    }
    
    /**
     * Validate API token format
     * @param apiToken The API token to validate
     * @return true if valid format, false otherwise
     */
    public static boolean isValidApiTokenFormat(String apiToken) {
        if (apiToken == null || apiToken.trim().isEmpty()) {
            return false;
        }
        return API_TOKEN_PATTERN.matcher(apiToken.trim()).matches();
    }
    
    /**
     * Sanitize input to prevent injection attacks
     * @param input The input string to sanitize
     * @return Sanitized string
     */
    public static String sanitizeInput(String input) {
        if (input == null) {
            return "";
        }
        
        // Remove potentially dangerous characters
        return input.trim()
                .replaceAll("[<>\"'&]", "")
                .replaceAll("\\p{Cntrl}", ""); // Remove control characters
    }
    
    /**
     * Hash sensitive data for logging (one-way hash)
     * @param data The data to hash
     * @return Hashed string for safe logging
     */
    public static String hashForLogging(String data) {
        if (data == null || data.isEmpty()) {
            return "empty";
        }
        
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(data.getBytes());
            StringBuilder hexString = new StringBuilder();
            
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            
            // Return only first 8 characters for logging
            return hexString.toString().substring(0, 8) + "...";
            
        } catch (NoSuchAlgorithmException e) {
            Log.e(TAG, "Error hashing data for logging", e);
            return "hash_error";
        }
    }
    
    /**
     * Validate all connection parameters
     * @param baseUrl Jira base URL
     * @param username Username or email
     * @param apiToken API token
     * @return Validation result with error message if invalid
     */
    public static ValidationResult validateConnectionParams(String baseUrl, String username, String apiToken) {
        // Check base URL
        if (!isValidJiraUrl(baseUrl)) {
            return new ValidationResult(false, "Invalid Jira URL. Must be HTTPS and properly formatted.");
        }
        
        // Check username/email
        if (username == null || username.trim().isEmpty()) {
            return new ValidationResult(false, "Username/email cannot be empty.");
        }
        
        // If it looks like an email, validate it
        if (username.contains("@") && !isValidEmail(username)) {
            return new ValidationResult(false, "Invalid email address format.");
        }
        
        // Check API token
        if (!isValidApiTokenFormat(apiToken)) {
            return new ValidationResult(false, "Invalid API token format. Token should be at least 20 characters long.");
        }
        
        return new ValidationResult(true, "Valid connection parameters.");
    }
    
    /**
     * Security recommendations for users
     * @return Array of security recommendations
     */
    public static String[] getSecurityRecommendations() {
        return new String[]{
                "Always use HTTPS URLs for Jira connections",
                "Use API tokens instead of passwords for authentication",
                "Regularly rotate your API tokens",
                "Never share your API tokens in code or logs",
                "Use environment variables or secure storage for credentials",
                "Enable two-factor authentication on your Jira account",
                "Monitor API usage in your Jira administration panel",
                "Use least-privilege principle for API token permissions"
        };
    }
    
    /**
     * Check if the app is running in debug mode
     * @param context Application context
     * @return true if in debug mode
     */
    public static boolean isDebugMode(Context context) {
        return (context.getApplicationInfo().flags & android.content.pm.ApplicationInfo.FLAG_DEBUGGABLE) != 0;
    }
    
    /**
     * Validation result class
     */
    public static class ValidationResult {
        private boolean valid;
        private String message;
        
        public ValidationResult(boolean valid, String message) {
            this.valid = valid;
            this.message = message;
        }
        
        public boolean isValid() {
            return valid;
        }
        
        public String getMessage() {
            return message;
        }
    }
}