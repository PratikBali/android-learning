package in.hydra.app1;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        // Add button to navigate to Jira integration
        Button btnJira = findViewById(R.id.btn_jira);
        if (btnJira != null) {
            btnJira.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MainActivity.this, JiraActivity.class);
                    startActivity(intent);
                }
            });
        }
    }
}
