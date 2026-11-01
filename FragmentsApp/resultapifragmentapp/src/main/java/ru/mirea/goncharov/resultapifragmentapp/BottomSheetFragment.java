package ru.mirea.goncharov.resultapifragmentapp;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

public class BottomSheetFragment extends BottomSheetDialogFragment {

    public static final String TAG = "BottomSheetFragment";
    private TextView textViewReceivedText;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_bottom_sheet, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        textViewReceivedText = view.findViewById(R.id.textViewReceivedText);
        Button buttonSend = view.findViewById(R.id.buttonSendResponseBack);

        // Listening for Fragment Result from parent fragment
        getParentFragmentManager().setFragmentResultListener("requestKey", getViewLifecycleOwner(), (requestKey, bundle) -> {
            String text = bundle.getString("key", "");
            Log.d(TAG, "Get text via Fragment Result API: " + text);
            textViewReceivedText.setText(String.format("Получено сообщение:\n«%s»", text));
        });

        buttonSend.setOnClickListener(v -> {
            Bundle responseBundle = new Bundle();
            responseBundle.putString("response_key", "Ответ из BottomSheet: запрос успешно подтвержден!");
            getParentFragmentManager().setFragmentResult("responseKey", responseBundle);
            dismiss();
        });
    }
}
