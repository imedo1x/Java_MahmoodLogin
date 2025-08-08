package com.example.mahmoodlogin;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    private TextView tvUserEmail, tvLoginTime;
    private Button btnLogout;
    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "LoginPrefs";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    private static final String KEY_LOGIN_TIME = "loginTime";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Initialize SharedPreferences
        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        // Initialize views
        initializeViews();

        // Display user information
        displayUserInfo();

        // Set up logout button
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                performLogout();
            }
        });
    }

    private void initializeViews() {
        tvUserEmail = findViewById(R.id.tvUserEmail);
        tvLoginTime = findViewById(R.id.tvLoginTime);
        btnLogout = findViewById(R.id.btnLogout);
    }

    private void displayUserInfo() {
        String email = sharedPreferences.getString(KEY_EMAIL, "No email found");
        String loginTime = sharedPreferences.getString(KEY_LOGIN_TIME, "No login time");

        tvUserEmail.setText("Email: " + email);
        tvLoginTime.setText("Last login: " + loginTime);
    }

    private void performLogout() {
        // Clear all saved data
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();

        // Show logout message
        Toast.makeText(this, "Logged out successfully!", Toast.LENGTH_SHORT).show();

        // Navigate back to login
        Intent intent = new Intent(HomeActivity.this, MainActivity.class);
        startActivity(intent);
        finish();
    }

    @Override
    public void onBackPressed() {
        // Prevent going back to login screen accidentally
        // You can customize this behavior
        super.onBackPressed();
    }
}