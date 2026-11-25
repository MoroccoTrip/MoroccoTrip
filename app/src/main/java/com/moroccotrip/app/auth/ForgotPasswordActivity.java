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

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        if (btnBackToLogin != null) {
            btnBackToLogin.setOnClickListener(v -> finish());
        }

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
}