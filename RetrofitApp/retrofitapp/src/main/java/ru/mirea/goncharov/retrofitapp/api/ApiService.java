package ru.mirea.goncharov.retrofitapp.api;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;
import ru.mirea.goncharov.retrofitapp.models.Todo;

public interface ApiService {

    @GET("todos")
    Call<List<Todo>> getTodos();

    @GET("todos")
    Call<List<Todo>> getTodosByUser(@Query("userId") int userId);

    @GET("todos/{id}")
    Call<Todo> getTodoById(@Path("id") int id);

    @POST("todos")
    Call<Todo> createTodo(@Body Todo todo);

    @PUT("todos/{id}")
    Call<Todo> replaceTodo(@Path("id") int id, @Body Todo todo);

    @PATCH("todos/{id}")
    Call<Todo> updateTodoStatus(@Path("id") int id, @Body Todo todo);

    @DELETE("todos/{id}")
    Call<Void> deleteTodo(@Path("id") int id);
}
