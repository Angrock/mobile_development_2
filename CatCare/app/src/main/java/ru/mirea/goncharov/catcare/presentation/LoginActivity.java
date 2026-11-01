package ru.mirea.goncharov.catcare.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import ru.mirea.goncharov.catcare.R;
import ru.mirea.goncharov.catcare.domain.models.User;
import ru.mirea.goncharov.catcare.presentation.viewmodels.AuthViewModel;
import ru.mirea.goncharov.catcare.presentation.viewmodels.CatCareViewModelFactory;

public class LoginActivity extends AppCompatActivity {

    private AuthViewModel authViewModel;

    private EditText editEmail;
    private EditText editPassword;
    private Button buttonSignIn;
    private Button buttonRegister;
    private Button buttonGuest;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        editEmail = findViewById(R.id.editEmail);
        editPassword = findViewById(R.id.editPassword);
        buttonSignIn = findViewById(R.id.buttonSignIn);
        buttonRegister = findViewById(R.id.buttonRegister);
        buttonGuest = findViewById(R.id.buttonGuest);

        // Инициализация ViewModel через фабрику
        CatCareViewModelFactory factory = new CatCareViewModelFactory(this);
        authViewModel = new ViewModelProvider(this, factory).get(AuthViewModel.class);

        // Подписка на состояние пользователя через LiveData
        authViewModel.getCurrentUser().observe(this, new Observer<User>() {
            @Override
            public void onChanged(User user) {
                if (user != null && !user.isGuest() && user.getEmail() != null) {
                    navigateToMain();
                }
            }
        });

        // Подписка на ошибки аутентификации
        authViewModel.getAuthError().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String errorMsg) {
                if (errorMsg != null) {
                    Toast.makeText(LoginActivity.this, errorMsg, Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Подписка на успешную аутентификацию
        authViewModel.getAuthSuccess().observe(this, new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean success) {
                if (Boolean.TRUE.equals(success)) {
                    navigateToMain();
                }
            }
        });

        buttonSignIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = editEmail.getText().toString().trim();
                String password = editPassword.getText().toString().trim();
                authViewModel.login(email, password);
            }
        });

        buttonRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = editEmail.getText().toString().trim();
                String password = editPassword.getText().toString().trim();
                authViewModel.register(email, password);
            }
        });

        buttonGuest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                authViewModel.loginAsGuest();
            }
        });
    }

    private void navigateToMain() {
        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}
