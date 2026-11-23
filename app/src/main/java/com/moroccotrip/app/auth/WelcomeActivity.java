package com.moroccotrip.app.auth;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.moroccotrip.app.R;

public class WelcomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        MaterialButton btnGetStarted = findViewById(R.id.btnGetStarted);
        MaterialButton btnSignIn = findViewById(R.id.btnSignIn);
        TextView tvExploreGuest = findViewById(R.id.tvExploreGuest);

        btnGetStarted.setOnClickListener(v ->
                Toast.makeText(this, "Navigation vers Register", Toast.LENGTH_SHORT).show()
        );

        btnSignIn.setOnClickListener(v ->
                Toast.makeText(this, "Navigation vers Login", Toast.LENGTH_SHORT).show()
        );

        tvExploreGuest.setOnClickListener(v ->
                Toast.makeText(this, "Navigation vers Home (Invité)", Toast.LENGTH_SHORT).show()
        );
    }
}