package com.moroccotrip.app.auth;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.moroccotrip.app.home.HomeActivity;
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

        // 4. Bouton Login -> Home
        btnLogin.setOnClickListener(v -> {
            String email = champEmail.getText().toString().trim();
            String password = champPassword.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill in email and password", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(this, HomeActivity.class);
                intent.putExtra("isGuest", false);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
            }
        });

        // 5. Bouton Forgot password? -> ForgotPasswordActivity
        btnForgotPassword.setOnClickListener(v ->
                startActivity(new Intent(this, ForgotPasswordActivity.class))
        );

        // 6. Bouton Continue as guest -> Home (invité)
        btnGuest.setOnClickListener(v -> {
            Intent intent = new Intent(this, HomeActivity.class);
            intent.putExtra("isGuest", true);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        // 7. Bouton Create an account -> RegisterActivity
        btnCreateAccount.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class))
        );
    }
}