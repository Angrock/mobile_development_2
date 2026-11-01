package ru.mirea.goncharov.fragmentapp;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class BlankFragment extends Fragment {

    public static final String TAG = "BlankFragment";

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        Log.d(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_blank, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        if (getArguments() != null) {
            int numberStudent = requireArguments().getInt("my_number_student", 0);
            Log.d(TAG, "Received student number via Bundle: " + numberStudent);
            TextView tv = view.findViewById(R.id.textViewStudentNumber);
            tv.setText(String.format("Номер по списку группы: %d", numberStudent));
        }
    }
}
