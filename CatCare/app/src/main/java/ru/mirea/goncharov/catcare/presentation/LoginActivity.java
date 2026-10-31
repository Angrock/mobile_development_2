package ru.mirea.goncharov.catcare.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import ru.mirea.goncharov.catcare.R;
import ru.mirea.goncharov.catcare.data.repository.AuthRepositoryImpl;
import ru.mirea.goncharov.catcare.domain.models.User;
import ru.mirea.goncharov.catcare.domain.repository.AuthRepository;
import ru.mirea.goncharov.catcare.domain.usecases.GetCurrentUserUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.LoginWithFirebaseUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.RegisterWithFirebaseUseCase;

public class LoginActivity extends AppCompatActivity {

    private EditText editEmail;
    private EditText editPassword;
    private Button buttonSignIn;
    private Button buttonRegister;
    private Button buttonGuest;

    private AuthRepository authRepository;
    private LoginWithFirebaseUseCase loginUseCase;
    private RegisterWithFirebaseUseCase registerUseCase;
    private GetCurrentUserUseCase getCurrentUserUseCase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Инициализация слоя Data и Use Cases
        authRepository = new AuthRepositoryImpl(this);
        loginUseCase = new LoginWithFirebaseUseCase(authRepository);
        registerUseCase = new RegisterWithFirebaseUseCase(authRepository);
        getCurrentUserUseCase = new GetCurrentUserUseCase(authRepository);

        editEmail = findViewById(R.id.editEmail);
        editPassword = findViewById(R.id.editPassword);
        buttonSignIn = findViewById(R.id.buttonSignIn);
        buttonRegister = findViewById(R.id.buttonRegister);
        buttonGuest = findViewById(R.id.buttonGuest);

        // Если пользователь уже авторизован, можно сразу перейти на главный экран
        User current = getCurrentUserUseCase.execute();
        if (current != null && !current.isGuest() && !TextUtils.isEmpty(current.getEmail())) {
            navigateToMain();
            return;
        }

        buttonSignIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = editEmail.getText().toString().trim();
                String password = editPassword.getText().toString().trim();

                if (TextUtils.isEmpty(email) || !email.contains("@")) {
                    editEmail.setError("Введите корректный email");
                    return;
                }
                if (TextUtils.isEmpty(password) || password.length() < 6) {
                    editPassword.setError("Пароль должен содержать не менее 6 символов");
                    return;
                }

                User user = loginUseCase.execute(email, password);
                if (user != null) {
                    Toast.makeText(LoginActivity.this, "Вход успешен: " + user.getUsername(), Toast.LENGTH_SHORT).show();
                    navigateToMain();
                } else {
                    Toast.makeText(LoginActivity.this, "Ошибка аутентификации Firebase", Toast.LENGTH_SHORT).show();
                }
            }
        });

        buttonRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = editEmail.getText().toString().trim();
                String password = editPassword.getText().toString().trim();

                if (TextUtils.isEmpty(email) || !email.contains("@")) {
                    editEmail.setError("Введите корректный email");
                    return;
                }
                if (TextUtils.isEmpty(password) || password.length() < 6) {
                    editPassword.setError("Пароль должен быть от 6 символов");
                    return;
                }

                String username = email.split("@")[0];
                User user = registerUseCase.execute(username, email, password);
                if (user != null) {
                    Toast.makeText(LoginActivity.this, "Регистрация завершена: " + user.getUsername(), Toast.LENGTH_SHORT).show();
                    navigateToMain();
                } else {
                    Toast.makeText(LoginActivity.this, "Ошибка регистрации", Toast.LENGTH_SHORT).show();
                }
            }
        });

        buttonGuest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                authRepository.loginAsGuest();
                Toast.makeText(LoginActivity.this, "Вход в гостевом режиме", Toast.LENGTH_SHORT).show();
                navigateToMain();
            }
        });
    }

    private void navigateToMain() {
        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}
