package ru.mirea.goncharov.catcare.presentation;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

import ru.mirea.goncharov.catcare.databinding.FragmentClassifierBinding;
import ru.mirea.goncharov.catcare.presentation.viewmodels.CatCareViewModelFactory;
import ru.mirea.goncharov.catcare.presentation.viewmodels.MainViewModel;

public class ClassifierFragment extends Fragment {

    private FragmentClassifierBinding binding;
    private MainViewModel mainViewModel;

    private final ActivityResultLauncher<String> pickImageLauncher =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    handleSelectedImage(uri);
                }
            });

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentClassifierBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        CatCareViewModelFactory factory = new CatCareViewModelFactory(requireContext());
        mainViewModel = new ViewModelProvider(requireActivity(), factory).get(MainViewModel.class);

        binding.buttonPickImage.setOnClickListener(v -> pickImageLauncher.launch("image/*"));

        mainViewModel.getClassificationResult().observe(getViewLifecycleOwner(), result -> {
            if (result != null) {
                binding.textClassificationLabel.setText(result.getLabel());
                binding.textClassificationConfidence.setText(
                        String.format("Уверенность: %s", result.getFormattedConfidence())
                );
                binding.textClassificationDescription.setText(result.getBreedDescription());
            }
        });
    }

    private void handleSelectedImage(Uri uri) {
        binding.imageClassifierPreview.setImageURI(uri);
        binding.textClassificationLabel.setText("Анализ изображения...");
        binding.textClassificationConfidence.setText("Уверенность: расчёт...");

        try {
            byte[] imageBytes = readBytesFromUri(uri);
            mainViewModel.classifyImage(imageBytes);
        } catch (IOException e) {
            Toast.makeText(requireContext(), "Не удалось прочитать файл: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private byte[] readBytesFromUri(Uri uri) throws IOException {
        try (InputStream inputStream = requireContext().getContentResolver().openInputStream(uri);
             ByteArrayOutputStream buffer = new ByteArrayOutputStream()) {
            if (inputStream == null) {
                throw new IOException("Пустой поток изображения");
            }
            byte[] chunk = new byte[8192];
            int bytesRead;
            while ((bytesRead = inputStream.read(chunk)) != -1) {
                buffer.write(chunk, 0, bytesRead);
            }
            return buffer.toByteArray();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
