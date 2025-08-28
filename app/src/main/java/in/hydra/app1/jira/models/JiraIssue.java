package in.hydra.app1.jira.models;

import com.google.gson.annotations.SerializedName;

/**
 * Jira Issue model class
 */
public class JiraIssue {
    
    @SerializedName("id")
    private String id;
    
    @SerializedName("key")
    private String key;
    
    @SerializedName("self")
    private String self;
    
    @SerializedName("fields")
    private JiraFields fields;
    
    // Constructors
    public JiraIssue() {}
    
    public JiraIssue(String key, JiraFields fields) {
        this.key = key;
        this.fields = fields;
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
    
    public String getSelf() {
        return self;
    }
    
    public void setSelf(String self) {
        this.self = self;
    }
    
    public JiraFields getFields() {
        return fields;
    }
    
    public void setFields(JiraFields fields) {
        this.fields = fields;
    }
    
    @Override
    public String toString() {
        return "JiraIssue{" +
                "id='" + id + '\'' +
                ", key='" + key + '\'' +
                ", fields=" + fields +
                '}';
    }
}