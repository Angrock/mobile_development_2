package ru.mirea.goncharov.resultapifragmentapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class DataFragment extends Fragment {

    private EditText editTextInfo;
    private TextView textViewFeedback;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_data, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        editTextInfo = view.findViewById(R.id.editTextInfo);
        textViewFeedback = view.findViewById(R.id.textViewFeedback);
        Button button = view.findViewById(R.id.buttonOpenBottomSheet);

        // Listening for reverse response from BottomSheetFragment
        getChildFragmentManager().setFragmentResultListener("responseKey", getViewLifecycleOwner(), (requestKey, bundle) -> {
            String response = bundle.getString("response_key", "");
            textViewFeedback.setText(String.format("Обратная связь:\n%s", response));
        });

        button.setOnClickListener(click -> {
            String text = editTextInfo.getText().toString();
            Bundle bundle = new Bundle();
            bundle.putString("key", text);

            getChildFragmentManager().setFragmentResult("requestKey", bundle);

            BottomSheetFragment bottomSheet = new BottomSheetFragment();
            bottomSheet.show(getChildFragmentManager(), "ModalBottomSheet");
        });
    }
}
