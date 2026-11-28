package com.moroccotrip.app.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.moroccotrip.app.home.HomeActivity;
import com.moroccotrip.app.R;

public class WelcomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        MaterialButton btnGetStarted = findViewById(R.id.btnGetStarted);
        MaterialButton btnSignIn = findViewById(R.id.btnSignIn);
        TextView tvExploreGuest = findViewById(R.id.tvExploreGuest);

        // Bouton Get Started : ouvre la page Register
        btnGetStarted.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class))
        );

        // Bouton Sign In : ouvre la page de connexion
        btnSignIn.setOnClickListener(v ->
                startActivity(new Intent(this, LoginActivity.class))
        );

        // Lien Explore as a guest : ouvre la page Home en mode invite
        tvExploreGuest.setOnClickListener(v -> {
            Intent intent = new Intent(this, HomeActivity.class);
            intent.putExtra("isGuest", true);
            startActivity(intent);
            finish();
        });
    }
}