package com.example.uniconnect;

import android.os.Bundle;
import android.view.View;

// Correct imports — all dashboards are in SAME package
//import com.example.uniconnect.StudentDashboard;
import com.example.uniconnect.LecturerDashboard;
import com.example.uniconnect.ClubDashboard;

public class HomeActivity extends BaseActivity {

    @Override
    protected boolean shouldCheckLogin() {
        return true;  // Only logged-in users can open Home
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        findViewById(R.id.btnGoToDashboard).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String role = getUserRole();

                if (role.equals("student")) {
                    goTo(StudentDashboard.class);
                } else if (role.equals("lecturer")) {
                    goTo(LecturerDashboard.class);
                } else if (role.equals("club")) {
                    goTo(ClubDashboard.class);
                }
            }
        });

        findViewById(R.id.btnLogout).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logout();
            }
        });
    }
}
