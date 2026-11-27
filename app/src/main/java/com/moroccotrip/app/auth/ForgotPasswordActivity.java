package com.moroccotrip.app.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.moroccotrip.app.R;

public class ForgotPasswordActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        TextView btnBack = findViewById(R.id.btnBackForgot);
        EditText etEmail = findViewById(R.id.etForgotEmail);
        MaterialButton btnSendReset = findViewById(R.id.btnSendResetLink);
        MaterialButton btnBackToLogin = findViewById(R.id.btnBackToLogin);

        // Fleche de retour : ouvre la page de connexion
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> goToLogin());
        }

        // Bouton pour revenir a la page de connexion
        if (btnBackToLogin != null) {
            btnBackToLogin.setOnClickListener(v -> goToLogin());
        }

        // Bouton Send reset link : ouvre la page Reset Password
        if (btnSendReset != null) {
            btnSendReset.setOnClickListener(v -> {
                String email = etEmail != null ? etEmail.getText().toString().trim() : "";
                if (email.isEmpty()) {
                    if (etEmail != null) {
                        etEmail.setError("Email required");
                    }
                    return;
                }
                Toast.makeText(this, "Reset link sent", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(ForgotPasswordActivity.this, ResetPasswordActivity.class));
            });
        }
    }

    // Ouvre la page de connexion
    private void goToLogin() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        finish();
    }
}