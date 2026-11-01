package ru.mirea.goncharov.listviewapp;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.listViewBooks);
        List<Book> books = generateBooksList();

        BookAdapter adapter = new BookAdapter(this, books);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Book selected = books.get(position);
            Toast.makeText(MainActivity.this,
                    "Выбрана книга: " + selected.getTitle() + " (" + selected.getAuthor() + ")",
                    Toast.LENGTH_SHORT).show();
        });
    }

    private List<Book> generateBooksList() {
        List<Book> list = new ArrayList<>();
        // Список авторов и книг для прочтения на ближайшие 30 лет (35 произведений)
        list.add(new Book("Чистая архитектура", "Роберт Мартин", 2017, "Архитектура ПО"));
        list.add(new Book("Совершенный код", "Стив Макконнелл", 2004, "Разработка ПО"));
        list.add(new Book("Паттерны проектирования (GoF)", "Э. Гамма, Р. Хелм, Р. Джонсон, Д. Влиссидес", 1994, "Инженерия ПО"));
        list.add(new Book("Предметно-ориентированное проектирование (DDD)", "Эрик Эванс", 2003, "Системный анализ"));
        list.add(new Book("Рефакторинг", "Мартин Фаулер", 1999, "Качество кода"));
        list.add(new Book("Грокаем алгоритмы", "Адитья Бхаргава", 2016, "Алгоритмы и структуры"));
        list.add(new Book("Искусство программирования (Том 1)", "Дональд Кнут", 1968, "Теория алгоритмов"));
        list.add(new Book("Искусство программирования (Том 2)", "Дональд Кнут", 1969, "Численные методы"));
        list.add(new Book("Искусство программирования (Том 3)", "Дональд Кнут", 1973, "Сортировка и поиск"));
        list.add(new Book("Java. Эффективное программирование", "Джошуа Блох", 2018, "Языки программирования"));
        list.add(new Book("Высоконагруженные приложения", "Мартин Клеппман", 2017, "Распределенные системы"));
        list.add(new Book("Структура и интерпретация компьютерных программ", "Х. Абельсон, Д. Сассман", 1984, "Computer Science"));
        list.add(new Book("Микросервисы: паттерны разработки", "Крис Ричардсон", 2018, "Архитектура систем"));
        list.add(new Book("Введение в машинное обучение с помощью Python", "А. Мюллер, С. Гвидо", 2016, "Искусственный интеллект"));
        list.add(new Book("Глубокое обучение", "Ян Гудфеллоу, И. Бенджио, А. Курвилль", 2016, "Нейронные сети"));
        list.add(new Book("Android. Программирование для профессионалов", "Брайан Харди, Билл Филлипс", 2021, "Мобильная разработка"));
        list.add(new Book("Kotlin в действии", "Дмитрий Жемеров, Светлана Исакова", 2017, "Мобильная разработка"));
        list.add(new Book("Чистый Agile", "Роберт Мартин", 2019, "Методологии разработки"));
        list.add(new Book("Философия Java", "Брюс Эккель", 2006, "Языки программирования"));
        list.add(new Book("Компьютерные сети", "Эндрю Таненбаум, Дэвид Уэзеролл", 2010, "Сетевые технологии"));
        list.add(new Book("Архитектура компьютера", "Эндрю Таненбаум, Тодд Остин", 2013, "Аппаратные системы"));
        list.add(new Book("Современные операционные системы", "Эндрю Таненбаум, Герберт Бос", 2014, "Системное ПО"));
        list.add(new Book("Семь языков за семь недель", "Брюс Тейт", 2010, "Парадигмы программирования"));
        list.add(new Book("Паттерны микросервисной архитектуры", "Сэм Ньюмен", 2015, "Распределенные системы"));
        list.add(new Book("Программист-прагматик", "Дэвид Томас, Эндрю Хант", 2019, "Инженерия ПО"));
        list.add(new Book("Экстремальное программирование", "Кент Бек", 2000, "Методологии"));
        list.add(new Book("Шаблоны интеграции корпоративных приложений", "Грегор Хоп, Бобби Вульф", 2003, "Системная интеграция"));
        list.add(new Book("Базы данных: проектирование и оптимизация", "Кристофер Дейт", 2003, "Базы данных"));
        list.add(new Book("Операционные системы: три простых фрагмента", "Р. Арпачи-Дюссо, А. Арпачи-Дюссо", 2018, "Системное ПО"));
        list.add(new Book("Криптография и защита информации", "Брюс Шнайер", 1996, "Информационная безопасность"));
        list.add(new Book("Код: тайный язык информатики", "Чарльз Петцольд", 1999, "Научно-популярная"));
        list.add(new Book("Хакинг: искусство эксплойта", "Джон Эриксон", 2008, "Информационная безопасность"));
        list.add(new Book("Машинное обучение без лишних слов", "Андрей Бурков", 2019, "Data Science"));
        list.add(new Book("Потоковая обработка данных", "Эндрю Псальтис", 2017, "Big Data"));
        list.add(new Book("Теория игр для инженеров", "Авинаш Диксит, Барри Нейлбафф", 2008, "Прикладная математика"));
        return list;
    }
}
