package com.log.loginpage;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    String usernameText, passwordText;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        EditText usernameET = findViewById(R.id.username);
        EditText passwordET = findViewById(R.id.password);

        Button button = findViewById(R.id.btn);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                usernameText = usernameET.getText().toString();
                passwordText = passwordET.getText().toString();
                if (usernameText.equals("admin") && passwordText.equals("123")) {
                    Toast.makeText(MainActivity.this, "hello user", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}