package ru.mirea.goncharov.retrofitapp;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import com.google.gson.Gson;

import org.junit.Test;

import ru.mirea.goncharov.retrofitapp.models.Todo;

public class RetrofitAppTest {

    @Test
    public void testTodoSerializationAndDeserialization() {
        String json = "{\"userId\":1,\"id\":10,\"title\":\"Test Todo Item\",\"completed\":true}";
        Gson gson = new Gson();

        Todo todo = gson.fromJson(json, Todo.class);
        assertNotNull(todo);
        assertEquals(Integer.valueOf(1), todo.getUserId());
        assertEquals(Integer.valueOf(10), todo.getId());
        assertEquals("Test Todo Item", todo.getTitle());
        assertTrue(todo.getCompleted());

        // Test serialization
        Todo patch = new Todo();
        patch.setCompleted(false);
        String patchJson = gson.toJson(patch);
        assertTrue(patchJson.contains("\"completed\":false"));
    }

    @Test
    public void testImageUrlDeterministicGeneration() {
        Todo todo1 = new Todo(1, 5, "Sample", false);
        assertEquals("https://picsum.photos/id/15/200/200", todo1.getImageUrl());

        Todo todo2 = new Todo(1, 85, "Sample 2", false);
        assertEquals("https://picsum.photos/id/15/200/200", todo2.getImageUrl());
    }
}
