package in.hydra.app1.jira.models;

import com.google.gson.annotations.SerializedName;

/**
 * Jira User model class
 */
public class JiraUser {
    
    @SerializedName("accountId")
    private String accountId;
    
    @SerializedName("emailAddress")
    private String emailAddress;
    
    @SerializedName("displayName")
    private String displayName;
    
    @SerializedName("active")
    private boolean active;
    
    @SerializedName("avatarUrls")
    private JiraAvatarUrls avatarUrls;
    
    // Constructors
    public JiraUser() {}
    
    public JiraUser(String accountId, String displayName, String emailAddress) {
        this.accountId = accountId;
        this.displayName = displayName;
        this.emailAddress = emailAddress;
    }
    
    // Getters and Setters
    public String getAccountId() {
        return accountId;
    }
    
    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }
    
    public String getEmailAddress() {
        return emailAddress;
    }
    
    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }
    
    public boolean isActive() {
        return active;
    }
    
    public void setActive(boolean active) {
        this.active = active;
    }
    
    public JiraAvatarUrls getAvatarUrls() {
        return avatarUrls;
    }
    
    public void setAvatarUrls(JiraAvatarUrls avatarUrls) {
        this.avatarUrls = avatarUrls;
    }
}