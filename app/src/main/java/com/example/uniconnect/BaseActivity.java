package com.example.uniconnect;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public abstract class BaseActivity extends AppCompatActivity {

    protected SharedPreferences prefs;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences("UniConnectPrefs", MODE_PRIVATE);

        // Only check login for dashboards & internal screens
        if (shouldCheckLogin() && !isLoggedIn()) {
            redirectToLogin();
        }
    }

    // DEFAULT: no login check
    protected boolean shouldCheckLogin() {
        return false;
    }

    protected boolean isLoggedIn() {
        return prefs.contains("userId") && prefs.contains("userRole");
    }

    protected String getUserRole() {
        return prefs.getString("userRole", "");
    }

    protected void goTo(Class<?> destination) {
        startActivity(new Intent(this, destination));
    }

    protected void goToClear(Class<?> destination) {
        Intent i = new Intent(this, destination);
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(i);
    }

    protected void logout() {
        prefs.edit().clear().apply();
        Toast.makeText(this, "Logged out", Toast.LENGTH_SHORT).show();
        goToClear(OpeningInterfaceActivity.class);
    }

    protected void redirectToLogin() {
        prefs.edit().clear().apply();
        goToClear(OpeningInterfaceActivity.class);
    }
}
