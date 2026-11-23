package com.moroccotrip.app.auth;

import android.os.Bundle;
import android.text.InputType;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.moroccotrip.app.R;

public class LoginActivity extends AppCompatActivity {

    private boolean motDePasseVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // 1. Récupérer tous les éléments du XML
        TextView btnRetour = findViewById(R.id.btnBackLogin);
        EditText champEmail = findViewById(R.id.etLoginEmail);
        EditText champPassword = findViewById(R.id.etLoginPassword);
        TextView btnShowHide = findViewById(R.id.tvTogglePassword);
        TextView btnForgotPassword = findViewById(R.id.tvForgotPassword);
        MaterialButton btnLogin = findViewById(R.id.btnLogin);
        MaterialButton btnGuest = findViewById(R.id.btnLoginGuest);
        LinearLayout btnCreateAccount = findViewById(R.id.layoutGoRegister);

        // 2. Retour vers l'écran Welcome
        btnRetour.setOnClickListener(v -> finish());

        // 3. Afficher ou cacher le mot de passe (Show / Hide)
        btnShowHide.setOnClickListener(v -> {
            if (motDePasseVisible) {
                champPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                btnShowHide.setText(R.string.login_show);
                motDePasseVisible = false;
            } else {
                champPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                btnShowHide.setText(R.string.login_hide);
                motDePasseVisible = true;
            }
        });

        // 4. Bouton Login
        btnLogin.setOnClickListener(v -> {
            String email = champEmail.getText().toString().trim();
            String password = champPassword.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill in email and password", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show();
            }
        });

        // 5. Bouton Forgot password?
        btnForgotPassword.setOnClickListener(v -> {
            // Plus tard : ouvrir ForgotPasswordActivity avec Intent
            Toast.makeText(this, "Forgot password", Toast.LENGTH_SHORT).show();
        });

        // 6. Bouton Continue as guest
        btnGuest.setOnClickListener(v -> {
            // Plus tard : ouvrir HomeActivity avec Intent
            Toast.makeText(this, "Continue as guest", Toast.LENGTH_SHORT).show();
        });

        // 7. Bouton Create an account
        btnCreateAccount.setOnClickListener(v -> {
            // Plus tard : ouvrir RegisterActivity avec Intent
            Toast.makeText(this, "Create an account", Toast.LENGTH_SHORT).show();
        });
    }
}