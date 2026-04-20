package com.example.scs;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        StorageHelper storageHelper = new StorageHelper(this);
        User user = storageHelper.getLoggedInUser();
        
        if (user == null) {
            startActivity(new Intent(this, LoginActivity.class));
        } else {
            navigateToDashboard(user);
        }
        finish();
    }

    private void navigateToDashboard(User user) {
        Intent intent;
        switch (user.getRole()) {
            case "Admin":
                intent = new Intent(this, AdminDashboardActivity.class);
                break;
            case "Problem Solver":
                intent = new Intent(this, SolverDashboardActivity.class);
                break;
            default:
                intent = new Intent(this, StudentDashboardActivity.class);
                break;
        }
        startActivity(intent);
    }
}
