package ru.mirea.goncharov.scrollviewapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.math.BigInteger;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        LinearLayout wrapper = findViewById(R.id.wrapper);
        LayoutInflater inflater = LayoutInflater.from(this);

        // Расчет геометрической прогрессии: b_n = b_1 * q^(n - 1), где b_1 = 1, q = 2
        // Всего 100 элементов (n = 1..100)
        BigInteger two = BigInteger.valueOf(2);

        for (int i = 0; i < 100; i++) {
            BigInteger value = two.pow(i);

            View itemView = inflater.inflate(R.layout.item_progression, wrapper, false);
            TextView textIndex = itemView.findViewById(R.id.textViewIndex);
            TextView textValue = itemView.findViewById(R.id.textViewValue);

            textIndex.setText(String.format("Элемент %d (2^%d)", i + 1, i));
            textValue.setText(value.toString());

            wrapper.addView(itemView);
        }
    }
}
