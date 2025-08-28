package in.hydra.app1.jira.models;

import com.google.gson.annotations.SerializedName;

/**
 * Jira Avatar URLs model class
 */
public class JiraAvatarUrls {
    
    @SerializedName("16x16")
    private String small;
    
    @SerializedName("24x24")
    private String medium;
    
    @SerializedName("32x32")
    private String large;
    
    @SerializedName("48x48")
    private String xLarge;
    
    // Constructors
    public JiraAvatarUrls() {}
    
    // Getters and Setters
    public String getSmall() {
        return small;
    }
    
    public void setSmall(String small) {
        this.small = small;
    }
    
    public String getMedium() {
        return medium;
    }
    
    public void setMedium(String medium) {
        this.medium = medium;
    }
    
    public String getLarge() {
        return large;
    }
    
    public void setLarge(String large) {
        this.large = large;
    }
    
    public String getxLarge() {
        return xLarge;
    }
    
    public void setxLarge(String xLarge) {
        this.xLarge = xLarge;
    }
}