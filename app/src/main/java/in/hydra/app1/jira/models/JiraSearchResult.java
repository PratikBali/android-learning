package in.hydra.app1.jira.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Jira Search Result model class
 */
public class JiraSearchResult {
    
    @SerializedName("expand")
    private String expand;
    
    @SerializedName("startAt")
    private int startAt;
    
    @SerializedName("maxResults")
    private int maxResults;
    
    @SerializedName("total")
    private int total;
    
    @SerializedName("issues")
    private List<JiraIssue> issues;
    
    // Constructors
    public JiraSearchResult() {}
    
    // Getters and Setters
    public String getExpand() {
        return expand;
    }
    
    public void setExpand(String expand) {
        this.expand = expand;
    }
    
    public int getStartAt() {
        return startAt;
    }
    
    public void setStartAt(int startAt) {
        this.startAt = startAt;
    }
    
    public int getMaxResults() {
        return maxResults;
    }
    
    public void setMaxResults(int maxResults) {
        this.maxResults = maxResults;
    }
    
    public int getTotal() {
        return total;
    }
    
    public void setTotal(int total) {
        this.total = total;
    }
    
    public List<JiraIssue> getIssues() {
        return issues;
    }
    
    public void setIssues(List<JiraIssue> issues) {
        this.issues = issues;
    }
}