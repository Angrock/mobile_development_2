package ru.mirea.goncharov.retrofitapp;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import ru.mirea.goncharov.retrofitapp.adapter.TodoAdapter;
import ru.mirea.goncharov.retrofitapp.api.ApiClient;
import ru.mirea.goncharov.retrofitapp.api.ApiService;
import ru.mirea.goncharov.retrofitapp.models.Todo;

public class MainActivity extends AppCompatActivity {

    public static final String TAG = "MainActivity";

    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private TextView textViewNetworkStatus;
    private Chip chipCircle;
    private Chip chipResize;
    private Chip chipPlaceholder;

    private TodoAdapter todoAdapter;
    private final List<Todo> todoList = new ArrayList<>();
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        progressBar = findViewById(R.id.progressBar);
        textViewNetworkStatus = findViewById(R.id.textViewNetworkStatus);
        chipCircle = findViewById(R.id.chipCircle);
        chipResize = findViewById(R.id.chipResize);
        chipPlaceholder = findViewById(R.id.chipPlaceholder);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        apiService = ApiClient.getApiService();

        todoAdapter = new TodoAdapter(this, todoList, (todo, isCompleted, holder) -> {
            updateTodoOnServer(todo, isCompleted, holder);
        });
        recyclerView.setAdapter(todoAdapter);

        setupPicassoControls();
        fetchTodos();
    }

    private void setupPicassoControls() {
        View.OnClickListener listener = v -> {
            boolean circle = chipCircle.isChecked();
            boolean resize = chipResize.isChecked();
            boolean placeholder = chipPlaceholder.isChecked();
            todoAdapter.setPicassoOptions(circle, resize, placeholder);
        };

        chipCircle.setOnClickListener(listener);
        chipResize.setOnClickListener(listener);
        chipPlaceholder.setOnClickListener(listener);
    }

    private void fetchTodos() {
        progressBar.setVisibility(View.VISIBLE);
        textViewNetworkStatus.setText("Загрузка списка задач с JSONPlaceholder...");

        Call<List<Todo>> call = apiService.getTodos();
        call.enqueue(new Callback<List<Todo>>() {
            @Override
            public void onResponse(Call<List<Todo>> call, Response<List<Todo>> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    todoList.clear();
                    todoList.addAll(response.body());
                    todoAdapter.notifyDataSetChanged();
                    textViewNetworkStatus.setText(String.format("Успешно загружено: %d задач (HTTP %d)", todoList.size(), response.code()));
                    Log.d(TAG, "onResponse: loaded " + todoList.size() + " items");
                } else {
                    textViewNetworkStatus.setText("Ошибка сервера: HTTP " + response.code());
                    Log.e(TAG, "onResponse error: " + response.code());
                    Toast.makeText(MainActivity.this, "Ошибка сервера: " + response.code(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Todo>> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                textViewNetworkStatus.setText("Сетевая ошибка: " + t.getMessage());
                Log.e(TAG, "onFailure: " + t.getMessage(), t);
                Toast.makeText(MainActivity.this, "Не удалось связаться с сервером: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

    private void updateTodoOnServer(Todo todo, boolean isCompleted, ru.mirea.goncharov.retrofitapp.adapter.TodoViewHolder holder) {
        Todo patchPayload = new Todo();
        patchPayload.setCompleted(isCompleted);

        textViewNetworkStatus.setText(String.format("Обновление задачи #%d на сервере...", todo.getId()));

        Call<Todo> updateCall = apiService.updateTodoStatus(todo.getId(), patchPayload);
        updateCall.enqueue(new Callback<Todo>() {
            @Override
            public void onResponse(Call<Todo> call, Response<Todo> response) {
                if (response.isSuccessful() && response.body() != null) {
                    todo.setCompleted(isCompleted);
                    textViewNetworkStatus.setText(String.format("Задача #%d успешно обновлена (HTTP %d)", todo.getId(), response.code()));
                    Toast.makeText(MainActivity.this, String.format("Задача #%d: статус %s", todo.getId(), isCompleted ? "выполнена" : "в процессе"), Toast.LENGTH_SHORT).show();
                    Log.d(TAG, "PATCH onResponse: updated item " + todo.getId() + " completed=" + isCompleted);
                } else {
                    holder.checkBoxCompleted.setChecked(!isCompleted);
                    textViewNetworkStatus.setText(String.format("Ошибка обновления #%d: HTTP %d", todo.getId(), response.code()));
                    Toast.makeText(MainActivity.this, "Ошибка обновления задачи: HTTP " + response.code(), Toast.LENGTH_SHORT).show();
                    Log.e(TAG, "PATCH error: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<Todo> call, Throwable t) {
                holder.checkBoxCompleted.setChecked(!isCompleted);
                textViewNetworkStatus.setText("Сетевая ошибка при обновлении: " + t.getMessage());
                Toast.makeText(MainActivity.this, "Сетевой сбой при обновлении: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                Log.e(TAG, "PATCH onFailure: " + t.getMessage(), t);
            }
        });
    }
}
