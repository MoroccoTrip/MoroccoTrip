package com.moroccotrip.app.auth;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.moroccotrip.app.R;

public class ResetPasswordActivity extends AppCompatActivity {

    private boolean isNewPasswordVisible = false;
    private boolean isConfirmPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        TextView btnBackReset = findViewById(R.id.btnBackReset);
        TextView tvToggleNewPassword = findViewById(R.id.tvToggleNewPassword);
        EditText etNewPassword = findViewById(R.id.etNewPassword);
        TextView tvToggleConfirmPassword = findViewById(R.id.tvToggleConfirmPassword);
        EditText etConfirmNewPassword = findViewById(R.id.etConfirmNewPassword);
        MaterialButton btnResetPassword = findViewById(R.id.btnResetPassword);
        MaterialButton btnBackToLoginFromReset = findViewById(R.id.btnBackToLoginFromReset);

        // Fleche de retour : ouvre la page Forgot Password
        btnBackReset.setOnClickListener(v -> {
            Intent intent = new Intent(this, ForgotPasswordActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });

        // Bouton pour revenir a la page de connexion
        btnBackToLoginFromReset.setOnClickListener(v -> {
            Intent intent = new Intent(this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });

        tvToggleNewPassword.setOnClickListener(v -> {
            isNewPasswordVisible = !isNewPasswordVisible;
            togglePasswordVisibility(etNewPassword, tvToggleNewPassword, isNewPasswordVisible);
        });

        tvToggleConfirmPassword.setOnClickListener(v -> {
            isConfirmPasswordVisible = !isConfirmPasswordVisible;
            togglePasswordVisibility(etConfirmNewPassword, tvToggleConfirmPassword, isConfirmPasswordVisible);
        });

        // Bouton Reset password : apres verification, ouvre la page de connexion
        btnResetPassword.setOnClickListener(v -> {
            String newPass = etNewPassword.getText().toString();
            String confirmPass = etConfirmNewPassword.getText().toString();

            if (newPass.isEmpty()) {
                etNewPassword.setError("New password required");
                etNewPassword.requestFocus();
            } else if (!isStrongPassword(newPass)) {
                etNewPassword.setError("Use 8+ characters, a number and a symbol.");
                etNewPassword.requestFocus();
            } else if (!newPass.equals(confirmPass)) {
                etConfirmNewPassword.setError("Passwords do not match");
                etConfirmNewPassword.requestFocus();
            } else {
                Toast.makeText(this, "Password updated successfully", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(this, LoginActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();
            }
        });
    }

    private void togglePasswordVisibility(EditText editText, TextView toggleText, boolean visible) {
        if (visible) {
            editText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            toggleText.setText(R.string.login_hide);
        } else {
            editText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            toggleText.setText(R.string.login_show);
        }
        editText.setSelection(editText.getText().length());
    }

    private boolean isStrongPassword(String password) {
        if (password.length() < 8) {
            return false;
        }
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasSymbol = password.matches(".*[^a-zA-Z0-9].*");
        return hasDigit && hasSymbol;
    }
}