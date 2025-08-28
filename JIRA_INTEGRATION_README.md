# Jira Integration for Android App

This document provides comprehensive instructions for integrating your Android application with your organization's Jira instance.

## Overview

The Jira integration allows your Android app to:
- Connect to your organization's Jira instance
- Retrieve projects and issues
- Search issues using JQL (Jira Query Language)
- Create and update issues
- Add comments to issues
- Handle authentication securely

## Prerequisites

1. **Jira Instance**: Access to your organization's Jira (Jira Cloud, Server, or Data Center)
2. **API Token**: Generate an API token from your Jira account
3. **Permissions**: Appropriate permissions to access projects and issues

## Setup Instructions

### 1. Generate Jira API Token

#### For Jira Cloud:
1. Go to your Atlassian Account Settings: https://id.atlassian.com/manage-profile/security/api-tokens
2. Click "Create API token"
3. Enter a label for your token (e.g., "Android App Integration")
4. Copy and securely store the generated token

#### For Jira Server/Data Center:
- Use your username and password, or configure OAuth if available
- Consult your Jira administrator for API access details

### 2. Configure the Integration

1. **Update Base URL**: In `JiraConfig.java`, replace `JIRA_BASE_URL` with your organization's Jira URL:
   ```java
   public static final String JIRA_BASE_URL = "https://your-organization.atlassian.net";
   ```

2. **Security Configuration**: Review and adjust security settings in `JiraSecurityHelper.java`

### 3. Dependencies

The following dependencies are automatically included in `build.gradle`:
```gradle
// Jira integration dependencies
implementation 'com.squareup.retrofit2:retrofit:2.9.0'
implementation 'com.squareup.retrofit2:converter-gson:2.9.0'
implementation 'com.squareup.okhttp3:logging-interceptor:4.9.3'
implementation 'com.google.code.gson:gson:2.8.9'
```

### 4. Permissions

The following permissions are added to `AndroidManifest.xml`:
```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

## Usage

### Basic Setup

```java
// Initialize Jira Manager
JiraManager jiraManager = new JiraManager(context);

// Connect to Jira
jiraManager.saveCredentials(
    "https://your-org.atlassian.net",  // Base URL
    "your-email@company.com",          // Username/Email
    "your-api-token"                   // API Token
);
```

### Common Operations

#### Get All Projects
```java
jiraManager.getProjects(new JiraManager.JiraCallback<List<JiraProject>>() {
    @Override
    public void onSuccess(List<JiraProject> projects) {
        // Handle successful response
        for (JiraProject project : projects) {
            Log.d("Jira", "Project: " + project.getName() + " (" + project.getKey() + ")");
        }
    }
    
    @Override
    public void onError(String error) {
        // Handle error
        Log.e("Jira", "Error: " + error);
    }
});
```

#### Search Issues
```java
String jql = "project = MYPROJECT AND status = 'To Do'";
jiraManager.searchIssues(jql, new JiraManager.JiraCallback<JiraSearchResult>() {
    @Override
    public void onSuccess(JiraSearchResult result) {
        Log.d("Jira", "Found " + result.getTotal() + " issues");
        for (JiraIssue issue : result.getIssues()) {
            Log.d("Jira", "Issue: " + issue.getKey() + " - " + issue.getFields().getSummary());
        }
    }
    
    @Override
    public void onError(String error) {
        Log.e("Jira", "Search error: " + error);
    }
});
```

#### Get Specific Issue
```java
jiraManager.getIssue("MYPROJECT-123", new JiraManager.JiraCallback<JiraIssue>() {
    @Override
    public void onSuccess(JiraIssue issue) {
        Log.d("Jira", "Issue: " + issue.getFields().getSummary());
        Log.d("Jira", "Status: " + issue.getFields().getStatus().getName());
    }
    
    @Override
    public void onError(String error) {
        Log.e("Jira", "Error: " + error);
    }
});
```

#### Create Issue
```java
jiraManager.createIssue(
    "MYPROJECT",           // Project key
    "Task",               // Issue type
    "New task from app",  // Summary
    "Task description",   // Description
    new JiraManager.JiraCallback<JiraIssue>() {
        @Override
        public void onSuccess(JiraIssue issue) {
            Log.d("Jira", "Created issue: " + issue.getKey());
        }
        
        @Override
        public void onError(String error) {
            Log.e("Jira", "Creation error: " + error);
        }
    }
);
```

## Security Considerations

### 1. Credential Storage
- API tokens are stored in Android's SharedPreferences
- Consider using Android Keystore for enhanced security in production
- Never hardcode credentials in your source code

### 2. Network Security
- All communication uses HTTPS
- Certificate pinning can be added for additional security
- Validate all user inputs to prevent injection attacks

### 3. Best Practices
- Use API tokens instead of passwords
- Regularly rotate API tokens
- Implement proper error handling
- Log securely (use `JiraSecurityHelper.hashForLogging()` for sensitive data)

### 4. Permissions
- Request only necessary Jira permissions
- Follow the principle of least privilege
- Monitor API usage through Jira administration

## Sample JQL Queries

```sql
-- Get all open issues in a project
project = MYPROJECT AND status != Done

-- Get issues assigned to you
assignee = currentUser()

-- Get high priority bugs
project = MYPROJECT AND priority = High AND type = Bug

-- Get recently created issues
project = MYPROJECT AND created >= -7d

-- Get issues with specific labels
project = MYPROJECT AND labels = mobile-app

-- Complex query with multiple conditions
project = MYPROJECT AND status in ("To Do", "In Progress") AND priority in (High, Critical) AND created >= -30d
```

## Error Handling

The integration includes comprehensive error handling:

- **Network errors**: Connection timeouts, no internet
- **Authentication errors**: Invalid credentials, expired tokens
- **API errors**: Invalid requests, insufficient permissions
- **Data errors**: Malformed responses, missing fields

## Testing the Integration

1. **Run the JiraActivity**: Navigate to the Jira integration screen in your app
2. **Enter credentials**: Input your Jira URL, username, and API token
3. **Test connection**: Click "Connect to Jira"
4. **Try operations**: Test getting projects, searching issues, etc.

## Troubleshooting

### Common Issues

1. **"Jira client not initialized"**
   - Ensure you've called `saveCredentials()` before using other methods

2. **"Failed to connect"**
   - Verify your Jira URL is correct and accessible
   - Check your internet connection
   - Ensure API token is valid

3. **"Authentication failed"**
   - Verify your username/email and API token
   - Check if your account has necessary permissions

4. **"No projects found"**
   - Ensure your account has permission to view projects
   - Check if projects exist in your Jira instance

### Debug Mode

Enable debug logging by checking `JiraSecurityHelper.isDebugMode()` and adjusting the logging level in `JiraClient`.

## API Reference

### JiraManager Methods

- `saveCredentials(baseUrl, username, apiToken)`: Save connection credentials
- `loadCredentials()`: Load previously saved credentials
- `getProjects(callback)`: Retrieve all accessible projects
- `getProject(projectKey, callback)`: Get specific project details
- `getIssue(issueKey, callback)`: Retrieve specific issue
- `searchIssues(jql, callback)`: Search issues using JQL
- `createIssue(projectKey, issueType, summary, description, callback)`: Create new issue
- `addComment(issueKey, comment, callback)`: Add comment to issue

### Security Helper Methods

- `isValidJiraUrl(url)`: Validate Jira URL format
- `isValidEmail(email)`: Validate email address
- `validateConnectionParams(url, username, token)`: Validate all connection parameters
- `sanitizeInput(input)`: Sanitize user input
- `hashForLogging(data)`: Hash sensitive data for safe logging

## Support

For additional help:
1. Check the Android Studio logcat for detailed error messages
2. Refer to the [Jira REST API documentation](https://developer.atlassian.com/cloud/jira/platform/rest/v3/)
3. Contact your Jira administrator for permission-related issues
4. Review the security recommendations in `JiraSecurityHelper.getSecurityRecommendations()`

## License

This integration code is provided as-is for your organization's use. Please ensure compliance with your organization's security policies and Atlassian's terms of service.