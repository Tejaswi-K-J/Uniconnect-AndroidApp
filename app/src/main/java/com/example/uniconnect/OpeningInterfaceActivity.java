package com.example.uniconnect;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;
import android.view.View;

public class OpeningInterfaceActivity extends AppCompatActivity {

    private static final String TAG = "OpeningInterfaceAct";
    private Button btnGetStarted, btnHaveAccount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        try {
            setContentView(R.layout.activity_opening_interface);
        } catch (Exception e) {
            Log.e(TAG, "setContentView failed", e);
            Toast.makeText(this, "Failed to load opening screen layout", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        // safe findViewById (null-checked)
        btnGetStarted = findViewById(R.id.btnGetStarted);
        btnHaveAccount = findViewById(R.id.btnHaveAccount);

        if (btnGetStarted == null || btnHaveAccount == null) {
            Log.e(TAG, "One or more buttons are null. Check activity_opening_interface.xml IDs.");
            Toast.makeText(this, "UI not found (buttons). Check layout IDs.", Toast.LENGTH_LONG).show();
            return;
        }

        btnGetStarted.setOnClickListener(v -> {
            safeStartActivity("RegisterActivity");
        });

        btnHaveAccount.setOnClickListener(v -> {
            safeStartActivity("LoginActivity");
        });
    }

    /**
     * Attempts to start activity by simple name. If the Activity class is missing or not declared,
     * it logs and shows a friendly toast instead of crashing.
     *
     * @param simpleName activity class simple name (e.g. "LoginActivity" or "RegisterActivity")
     */
    private void safeStartActivity(String simpleName) {
        try {
            // Build full class name based on your package
            String packageName = getPackageName();
            String fullClassName = packageName + "." + simpleName;
            Class<?> cls = Class.forName(fullClassName);

            // Verify it's declared in manifest (try-catch starting intent)
            Intent intent = new Intent(this, cls);
            startActivity(intent);
        } catch (ClassNotFoundException cnf) {
            Log.e(TAG, "Target activity class not found: " + simpleName, cnf);
            Toast.makeText(this, "App error: activity " + simpleName + " not found. Check manifest.", Toast.LENGTH_LONG).show();
        } catch (Exception ex) {
            Log.e(TAG, "Failed to start activity: " + simpleName, ex);
            Toast.makeText(this, "Unable to open screen: " + simpleName, Toast.LENGTH_LONG).show();
        }
    }
}
