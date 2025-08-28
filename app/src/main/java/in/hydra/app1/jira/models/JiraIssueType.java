package in.hydra.app1.jira.models;

import com.google.gson.annotations.SerializedName;

/**
 * Jira Issue Type model class
 */
public class JiraIssueType {
    
    @SerializedName("id")
    private String id;
    
    @SerializedName("name")
    private String name;
    
    @SerializedName("description")
    private String description;
    
    @SerializedName("iconUrl")
    private String iconUrl;
    
    @SerializedName("subtask")
    private boolean subtask;
    
    // Constructors
    public JiraIssueType() {}
    
    public JiraIssueType(String id, String name) {
        this.id = id;
        this.name = name;
    }
    
    // Getters and Setters
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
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
    
    public String getIconUrl() {
        return iconUrl;
    }
    
    public void setIconUrl(String iconUrl) {
        this.iconUrl = iconUrl;
    }
    
    public boolean isSubtask() {
        return subtask;
    }
    
    public void setSubtask(boolean subtask) {
        this.subtask = subtask;
    }
}