package in.hydra.app1.jira.models;

import com.google.gson.annotations.SerializedName;

/**
 * Jira Status Category model class
 */
public class JiraStatusCategory {
    
    @SerializedName("id")
    private String id;
    
    @SerializedName("name")
    private String name;
    
    @SerializedName("key")
    private String key;
    
    @SerializedName("colorName")
    private String colorName;
    
    // Constructors
    public JiraStatusCategory() {}
    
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
    
    public String getKey() {
        return key;
    }
    
    public void setKey(String key) {
        this.key = key;
    }
    
    public String getColorName() {
        return colorName;
    }
    
    public void setColorName(String colorName) {
        this.colorName = colorName;
    }
}