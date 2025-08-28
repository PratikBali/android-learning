package in.hydra.app1.jira.models;

import com.google.gson.annotations.SerializedName;

/**
 * Jira Issue Fields model class
 */
public class JiraFields {
    
    @SerializedName("summary")
    private String summary;
    
    @SerializedName("description")
    private String description;
    
    @SerializedName("status")
    private JiraStatus status;
    
    @SerializedName("priority")
    private JiraPriority priority;
    
    @SerializedName("assignee")
    private JiraUser assignee;
    
    @SerializedName("reporter")
    private JiraUser reporter;
    
    @SerializedName("project")
    private JiraProject project;
    
    @SerializedName("issuetype")
    private JiraIssueType issueType;
    
    @SerializedName("created")
    private String created;
    
    @SerializedName("updated")
    private String updated;
    
    // Constructors
    public JiraFields() {}
    
    // Getters and Setters
    public String getSummary() {
        return summary;
    }
    
    public void setSummary(String summary) {
        this.summary = summary;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public JiraStatus getStatus() {
        return status;
    }
    
    public void setStatus(JiraStatus status) {
        this.status = status;
    }
    
    public JiraPriority getPriority() {
        return priority;
    }
    
    public void setPriority(JiraPriority priority) {
        this.priority = priority;
    }
    
    public JiraUser getAssignee() {
        return assignee;
    }
    
    public void setAssignee(JiraUser assignee) {
        this.assignee = assignee;
    }
    
    public JiraUser getReporter() {
        return reporter;
    }
    
    public void setReporter(JiraUser reporter) {
        this.reporter = reporter;
    }
    
    public JiraProject getProject() {
        return project;
    }
    
    public void setProject(JiraProject project) {
        this.project = project;
    }
    
    public JiraIssueType getIssueType() {
        return issueType;
    }
    
    public void setIssueType(JiraIssueType issueType) {
        this.issueType = issueType;
    }
    
    public String getCreated() {
        return created;
    }
    
    public void setCreated(String created) {
        this.created = created;
    }
    
    public String getUpdated() {
        return updated;
    }
    
    public void setUpdated(String updated) {
        this.updated = updated;
    }
}