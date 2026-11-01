package ru.mirea.goncharov.picassoapp;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private GalleryAdapter adapter;
    private Chip chipCircle;
    private Chip chipResize;
    private Chip chipRotate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerViewGallery);
        chipCircle = findViewById(R.id.chipGalleryCircle);
        chipResize = findViewById(R.id.chipGalleryResize);
        chipRotate = findViewById(R.id.chipGalleryRotate);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<GalleryItem> items = new ArrayList<>();
        items.add(new GalleryItem("Архитектурный комплекс РТУ МИРЭА", "Центральный кампус на проспекте Вернадского, 78", "https://picsum.photos/id/1018/800/500"));
        items.add(new GalleryItem("Вычислительный кластер ИКЦТ", "Высокопроизводительные серверные стойки и GPU", "https://picsum.photos/id/1015/800/500"));
        items.add(new GalleryItem("Мобильная разработка в Android Studio", "Проектирование интерфейсов Jetpack и Material 3", "https://picsum.photos/id/1060/800/500"));
        items.add(new GalleryItem("Лаборатория искусственного интеллекта", "Нейросетевые модели и распределенные вычисления", "https://picsum.photos/id/1033/800/500"));
        items.add(new GalleryItem("Горный пейзаж (проверка кэша)", "Демонстрация L1/L2 кэширования графических битмапов", "https://picsum.photos/id/1040/800/500"));
        items.add(new GalleryItem("Тестирование ошибки сети (Error Fallback)", "Несуществующий URL для проверки R.drawable.ic_error_image", "https://invalid-non-existing-domain-test.xyz/image_404.jpg"));

        adapter = new GalleryAdapter(this, items);
        recyclerView.setAdapter(adapter);

        View.OnClickListener listener = v -> {
            boolean circle = chipCircle.isChecked();
            boolean resize = chipResize.isChecked();
            int rotate = chipRotate.isChecked() ? 90 : 0;
            adapter.updateSettings(circle, resize, true, rotate);
        };

        chipCircle.setOnClickListener(listener);
        chipResize.setOnClickListener(listener);
        chipRotate.setOnClickListener(listener);
    }
}
