package ru.mirea.goncharov.recyclerviewapp;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private EventAdapter adapter;
    private List<HistoricalEvent> eventList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerViewEvents);
        Button buttonLinear = findViewById(R.id.buttonLinear);
        Button buttonGrid = findViewById(R.id.buttonGrid);

        eventList = generateHistoricalEvents();
        adapter = new EventAdapter(this, eventList);
        recyclerView.setAdapter(adapter);

        // По умолчанию вертикальный LinearLayoutManager
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(linearLayoutManager);

        // Разделитель между элементами списка
        DividerItemDecoration divider = new DividerItemDecoration(this, linearLayoutManager.getOrientation());
        recyclerView.addItemDecoration(divider);

        // Переключение режимов отображения списка (Linear vs Grid)
        buttonLinear.setOnClickListener(v -> {
            recyclerView.setLayoutManager(new LinearLayoutManager(MainActivity.this));
        });

        buttonGrid.setOnClickListener(v -> {
            recyclerView.setLayoutManager(new GridLayoutManager(MainActivity.this, 2));
        });
    }

    private List<HistoricalEvent> generateHistoricalEvents() {
        List<HistoricalEvent> list = new ArrayList<>();
        list.add(new HistoricalEvent("1", "Первый полёт человека в космос", "1961",
                "12 апреля 1961 года советский космонавт Юрий Гагарин на корабле «Восток-1» совершил первый в истории человечества орбитальный полёт.",
                "Новейшая история"));
        list.add(new HistoricalEvent("2", "Создание первой ЭВМ ENIAC", "1945",
                "Запуск первого в мире универсального электронного цифрового компьютера ЭНИАК, открывшего эпоху современных вычислительных машин.",
                "XX век"));
        list.add(new HistoricalEvent("3", "Запуск сети ARPANET", "1969",
                "29 октября 1969 года передан первый пакет данных между узлами сети в Стэнфорде и Лос-Анджелесе — рождение глобальной сети Интернет.",
                "Информационная эра"));
        list.add(new HistoricalEvent("4", "Открытие структуры ДНК", "1953",
                "Джеймс Уотсон и Фрэнсис Крик опубликовали структуру двойной спирали дезоксирибонуклеиновой кислоты.",
                "XX век"));
        list.add(new HistoricalEvent("5", "Создание первого полупроводникового транзистора", "1947",
                "Джон Бардин, Уолтер Браттейн и Уильям Шокли в Bell Labs создали биполярный транзистор, ставший основой микроэлектроники.",
                "XX век"));
        list.add(new HistoricalEvent("6", "Высадка человека на Луну", "1969",
                "Американская миссия «Аполлон-11» совершила посадку на Луну; Нил Армстронг и Базз Олдрин впервые ступили на лунный грунт.",
                "Космическая эра"));
        list.add(new HistoricalEvent("7", "Закон всемирного тяготения Ньютона", "1687",
                "Исаак Ньютон опубликовал фундаментальный труд «Математические начала натуральной философии», заложив основы классической механики.",
                "Эпоха Просвещения"));
        list.add(new HistoricalEvent("8", "Создание Всемирной паутины (WWW)", "1989",
                "Тим Бернерс-Ли в ЦЕРНе предложил концепцию глобального гипертекстового проекта, создав первый веб-сервер и протокол HTTP.",
                "Компьютерная революция"));
        list.add(new HistoricalEvent("9", "Запуск Первого искусственного спутника Земли", "1957",
                "4 октября 1957 года СССР запустил на орбиту аппарат «Спутник-1», положивший начало космической эре цивилизации.",
                "XX век"));
        list.add(new HistoricalEvent("10", "Изобретение книгопечатания", "1440",
                "Иоганн Гутенберг создал способ книгопечатания подвижными литерами, открыв эпоху массового распространения знаний.",
                "Возрождение"));
        list.add(new HistoricalEvent("11", "Создание реляционной модели данных", "1970",
                "Эдгар Кодд опубликовал статью о реляционной модели данных, определившей архитектуру современных СУБД на десятилетия вперёд.",
                "Информатика"));
        list.add(new HistoricalEvent("12", "Разработка первого микропроцессора Intel 4004", "1971",
                "Федерико Фаджин и Тед Хофф создали первый в мире 4-битный микропроцессор на одном кремниевом кристалле.",
                "Эра микрочипов"));
        return list;
    }
}
