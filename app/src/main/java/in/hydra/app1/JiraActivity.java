package in.hydra.app1;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import in.hydra.app1.jira.JiraManager;
import in.hydra.app1.jira.models.JiraIssue;
import in.hydra.app1.jira.models.JiraProject;
import in.hydra.app1.jira.models.JiraSearchResult;

import java.util.List;

/**
 * Sample Activity demonstrating Jira integration
 */
public class JiraActivity extends AppCompatActivity {
    
    private static final String TAG = "JiraActivity";
    
    private JiraManager jiraManager;
    private EditText etBaseUrl, etUsername, etApiToken, etProjectKey, etJql, etIssueKey;
    private TextView tvResults;
    private Button btnConnect, btnGetProjects, btnGetProject, btnSearchIssues, btnGetIssue;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jira);
        
        // Initialize Jira Manager
        jiraManager = new JiraManager(this);
        
        // Initialize views
        initViews();
        
        // Set click listeners
        setClickListeners();
        
        // Try to load saved credentials
        if (jiraManager.hasCredentials()) {
            jiraManager.loadCredentials();
            tvResults.setText("Credentials loaded from preferences");
        }
    }
    
    private void initViews() {
        etBaseUrl = findViewById(R.id.et_base_url);
        etUsername = findViewById(R.id.et_username);
        etApiToken = findViewById(R.id.et_api_token);
        etProjectKey = findViewById(R.id.et_project_key);
        etJql = findViewById(R.id.et_jql);
        etIssueKey = findViewById(R.id.et_issue_key);
        tvResults = findViewById(R.id.tv_results);
        btnConnect = findViewById(R.id.btn_connect);
        btnGetProjects = findViewById(R.id.btn_get_projects);
        btnGetProject = findViewById(R.id.btn_get_project);
        btnSearchIssues = findViewById(R.id.btn_search_issues);
        btnGetIssue = findViewById(R.id.btn_get_issue);
        
        // Set default values
        etBaseUrl.setText("https://your-org.atlassian.net");
        etJql.setText("project = MYPROJECT");
    }
    
    private void setClickListeners() {
        btnConnect.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                connectToJira();
            }
        });
        
        btnGetProjects.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getProjects();
            }
        });
        
        btnGetProject.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getProject();
            }
        });
        
        btnSearchIssues.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                searchIssues();
            }
        });
        
        btnGetIssue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getIssue();
            }
        });
    }
    
    private void connectToJira() {
        String baseUrl = etBaseUrl.getText().toString().trim();
        String username = etUsername.getText().toString().trim();
        String apiToken = etApiToken.getText().toString().trim();
        
        if (baseUrl.isEmpty() || username.isEmpty() || apiToken.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // Save credentials
        jiraManager.saveCredentials(baseUrl, username, apiToken);
        
        tvResults.setText("Connected to Jira successfully!\\nBase URL: " + baseUrl + "\\nUsername: " + username);
        Toast.makeText(this, "Connected to Jira", Toast.LENGTH_SHORT).show();
    }
    
    private void getProjects() {
        tvResults.setText("Loading projects...");
        
        jiraManager.getProjects(new JiraManager.JiraCallback<List<JiraProject>>() {
            @Override
            public void onSuccess(List<JiraProject> projects) {
                StringBuilder result = new StringBuilder("Projects:\\n\\n");
                for (JiraProject project : projects) {
                    result.append("Key: ").append(project.getKey())
                            .append("\\nName: ").append(project.getName())
                            .append("\\nDescription: ").append(project.getDescription())
                            .append("\\n\\n");
                }
                tvResults.setText(result.toString());
                Toast.makeText(JiraActivity.this, "Projects loaded successfully", Toast.LENGTH_SHORT).show();
            }
            
            @Override
            public void onError(String error) {
                tvResults.setText("Error loading projects: " + error);
                Toast.makeText(JiraActivity.this, "Error: " + error, Toast.LENGTH_SHORT).show();
                Log.e(TAG, "Error loading projects: " + error);
            }
        });
    }
    
    private void getProject() {
        String projectKey = etProjectKey.getText().toString().trim();
        if (projectKey.isEmpty()) {
            Toast.makeText(this, "Please enter project key", Toast.LENGTH_SHORT).show();
            return;
        }
        
        tvResults.setText("Loading project...");
        
        jiraManager.getProject(projectKey, new JiraManager.JiraCallback<JiraProject>() {
            @Override
            public void onSuccess(JiraProject project) {
                String result = "Project Details:\\n\\n" +
                        "Key: " + project.getKey() + "\\n" +
                        "Name: " + project.getName() + "\\n" +
                        "Description: " + project.getDescription() + "\\n" +
                        "Project Type: " + project.getProjectTypeKey();
                tvResults.setText(result);
                Toast.makeText(JiraActivity.this, "Project loaded successfully", Toast.LENGTH_SHORT).show();
            }
            
            @Override
            public void onError(String error) {
                tvResults.setText("Error loading project: " + error);
                Toast.makeText(JiraActivity.this, "Error: " + error, Toast.LENGTH_SHORT).show();
                Log.e(TAG, "Error loading project: " + error);
            }
        });
    }
    
    private void searchIssues() {
        String jql = etJql.getText().toString().trim();
        if (jql.isEmpty()) {
            Toast.makeText(this, "Please enter JQL query", Toast.LENGTH_SHORT).show();
            return;
        }
        
        tvResults.setText("Searching issues...");
        
        jiraManager.searchIssues(jql, new JiraManager.JiraCallback<JiraSearchResult>() {
            @Override
            public void onSuccess(JiraSearchResult searchResult) {
                StringBuilder result = new StringBuilder("Search Results:\\n\\n");
                result.append("Total: ").append(searchResult.getTotal()).append("\\n\\n");
                
                for (JiraIssue issue : searchResult.getIssues()) {
                    result.append("Key: ").append(issue.getKey()).append("\\n");
                    if (issue.getFields() != null) {
                        result.append("Summary: ").append(issue.getFields().getSummary()).append("\\n");
                        if (issue.getFields().getStatus() != null) {
                            result.append("Status: ").append(issue.getFields().getStatus().getName()).append("\\n");
                        }
                    }
                    result.append("\\n");
                }
                
                tvResults.setText(result.toString());
                Toast.makeText(JiraActivity.this, "Search completed", Toast.LENGTH_SHORT).show();
            }
            
            @Override
            public void onError(String error) {
                tvResults.setText("Error searching issues: " + error);
                Toast.makeText(JiraActivity.this, "Error: " + error, Toast.LENGTH_SHORT).show();
                Log.e(TAG, "Error searching issues: " + error);
            }
        });
    }
    
    private void getIssue() {
        String issueKey = etIssueKey.getText().toString().trim();
        if (issueKey.isEmpty()) {
            Toast.makeText(this, "Please enter issue key", Toast.LENGTH_SHORT).show();
            return;
        }
        
        tvResults.setText("Loading issue...");
        
        jiraManager.getIssue(issueKey, new JiraManager.JiraCallback<JiraIssue>() {
            @Override
            public void onSuccess(JiraIssue issue) {
                StringBuilder result = new StringBuilder("Issue Details:\\n\\n");
                result.append("Key: ").append(issue.getKey()).append("\\n");
                
                if (issue.getFields() != null) {
                    result.append("Summary: ").append(issue.getFields().getSummary()).append("\\n");
                    result.append("Description: ").append(issue.getFields().getDescription()).append("\\n");
                    
                    if (issue.getFields().getStatus() != null) {
                        result.append("Status: ").append(issue.getFields().getStatus().getName()).append("\\n");
                    }
                    
                    if (issue.getFields().getPriority() != null) {
                        result.append("Priority: ").append(issue.getFields().getPriority().getName()).append("\\n");
                    }
                    
                    if (issue.getFields().getAssignee() != null) {
                        result.append("Assignee: ").append(issue.getFields().getAssignee().getDisplayName()).append("\\n");
                    }
                    
                    result.append("Created: ").append(issue.getFields().getCreated()).append("\\n");
                    result.append("Updated: ").append(issue.getFields().getUpdated()).append("\\n");
                }
                
                tvResults.setText(result.toString());
                Toast.makeText(JiraActivity.this, "Issue loaded successfully", Toast.LENGTH_SHORT).show();
            }
            
            @Override
            public void onError(String error) {
                tvResults.setText("Error loading issue: " + error);
                Toast.makeText(JiraActivity.this, "Error: " + error, Toast.LENGTH_SHORT).show();
                Log.e(TAG, "Error loading issue: " + error);
            }
        });
    }
}