package in.hydra.app1.jira.models;

import com.google.gson.annotations.SerializedName;

/**
 * Jira Project model class
 */
public class JiraProject {
    
    @SerializedName("id")
    private String id;
    
    @SerializedName("key")
    private String key;
    
    @SerializedName("name")
    private String name;
    
    @SerializedName("description")
    private String description;
    
    @SerializedName("lead")
    private JiraUser lead;
    
    @SerializedName("projectTypeKey")
    private String projectTypeKey;
    
    @SerializedName("avatarUrls")
    private JiraAvatarUrls avatarUrls;
    
    // Constructors
    public JiraProject() {}
    
    public JiraProject(String id, String key, String name) {
        this.id = id;
        this.key = key;
        this.name = name;
    }
    
    // Getters and Setters
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getKey() {
        return key;
    }
    
    public void setKey(String key) {
        this.key = key;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public JiraUser getLead() {
        return lead;
    }
    
    public void setLead(JiraUser lead) {
        this.lead = lead;
    }
    
    public String getProjectTypeKey() {
        return projectTypeKey;
    }
    
    public void setProjectTypeKey(String projectTypeKey) {
        this.projectTypeKey = projectTypeKey;
    }
    
    public JiraAvatarUrls getAvatarUrls() {
        return avatarUrls;
    }
    
    public void setAvatarUrls(JiraAvatarUrls avatarUrls) {
        this.avatarUrls = avatarUrls;
    }
}